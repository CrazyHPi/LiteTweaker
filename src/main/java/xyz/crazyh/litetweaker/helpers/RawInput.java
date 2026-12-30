package xyz.crazyh.litetweaker.helpers;

import net.java.games.input.Controller;
import net.java.games.input.Mouse;
import net.java.games.input.RawInputEnvironmentPlugin;
import net.minecraft.util.MouseHelper;
import net.minecraft.util.Util;
import xyz.crazyh.litetweaker.LiteTweaker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public final class RawInput {
    // Leave room for scheduling delays. JInput's default of 32 reports lasts only 4 ms at 8000 Hz.
    private static final int BUFFER_SIZE = 2048;
    private static final long ACTIVE_INTERVAL_NANOS = TimeUnit.MICROSECONDS.toNanos(500);
    private static final long IDLE_INTERVAL_NANOS = TimeUnit.MILLISECONDS.toNanos(4);
    private static final long IDLE_AFTER_NANOS = TimeUnit.MILLISECONDS.toNanos(10);
    private static final long FALLBACK_DELAY_NANOS = TimeUnit.MILLISECONDS.toNanos(100);

    private static boolean started; // Only accessed on the client thread.
    private static volatile RawInput backend;

    private final Mouse[] mice;
    private Motion motion; // Null while disabled or unfocused. Guarded by this.

    RawInput(Mouse... mice) {
        this.mice = mice;
        for (Mouse mouse : mice) {
            mouse.setEventQueueSize(BUFFER_SIZE);
        }
    }

    private static RawInput discover() {
        if (Util.getOSType() != Util.EnumOS.WINDOWS) {
            return null;
        }

        RawInputEnvironmentPlugin environment = new RawInputEnvironmentPlugin();
        List<Mouse> mice = new ArrayList<>();
        for (Controller controller : environment.getControllers()) {
            if (controller instanceof Mouse) {
                Mouse mouse = (Mouse) controller;
                if (mouse.getX() != null && mouse.getY() != null) {
                    mice.add(mouse);
                }
            }
        }

        if (mice.isEmpty()) {
            LiteTweaker.LOGGER.warn("No Windows Raw Input mouse available, using vanilla mouse input");
            return null;
        }
        return new RawInput(mice.toArray(new Mouse[0]));
    }

    // Called on the client thread after LWJGL has consumed its own deltas.
    public static void update(MouseHelper helper) {
        if (!started) {
            started = true;
            Thread worker = new Thread(RawInput::runWorker, "LiteTweaker Raw Input");
            worker.setDaemon(true);
            worker.start();
        }

        RawInput input = backend;
        if (input != null) {
            input.read(helper, System.nanoTime());
        }
    }

    public static void reset() {
        RawInput input = backend;
        if (input != null) {
            input.discardMotion();
        }
    }

    private static void runWorker() {
        try {
            RawInput input = discover();
            if (input != null) {
                backend = input;
                input.pollLoop();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (RuntimeException | LinkageError error) {
            LiteTweaker.LOGGER.warn("Raw Input stopped, using vanilla mouse input", error);
        } finally {
            backend = null;
        }
    }

    void pollLoop() throws InterruptedException {
        long lastMotion = System.nanoTime();
        while (!Thread.currentThread().isInterrupted()) {
            boolean moved = poll();
            long now = System.nanoTime();
            if (moved) {
                lastMotion = now;
            }
            // A 250 Hz mouse can go 4 ms between reports even in continuous motion.
            LockSupport.parkNanos(now - lastMotion < IDLE_AFTER_NANOS ? ACTIVE_INTERVAL_NANOS : IDLE_INTERVAL_NANOS);
        }
    }

    boolean poll() throws InterruptedException {
        final Motion current;
        synchronized (this) {
            while (motion == null) {
                wait();
            }
            current = motion;
        }

        // Never hold the client thread's lock while draining JInput's device queues.
        int dx = 0;
        int dy = 0;
        boolean polled = false;
        for (int i = 0; i < mice.length; i++) {
            Mouse mouse = mice[i];
            if (mouse == null) {
                continue;
            }
            try {
                if (mouse.poll()) {
                    // Each relative axis already contains the sum of all queued reports.
                    dx += (int) mouse.getX().getPollData();
                    dy -= (int) mouse.getY().getPollData();
                    polled = true;
                }
            } catch (RuntimeException | LinkageError error) {
                mice[i] = null;
                LiteTweaker.LOGGER.warn("Could not read a Raw Input mouse", error);
            }
        }

        synchronized (this) {
            // A reset can happen while a device is being polled.
            if (motion != current) {
                return false;
            }
            if (!polled || current.discardPending) {
                current.discardPending = !polled;
                current.receiving = false;
                return false;
            }
            if (dx == 0 && dy == 0) {
                return false;
            }
            current.dx += dx;
            current.dy += dy;
            current.pending = true;
            return true;
        }
    }

    synchronized void discardMotion() {
        motion = null;
    }

    synchronized void read(MouseHelper helper, long now) {
        if (motion == null) {
            motion = new Motion();
            notifyAll();
            return;
        }

        // Start the fallback timer at consumption so long frames never expire unread motion.
        if (motion.pending) {
            motion.pending = false;
            motion.receiving = true;
            motion.lastMovement = now;
        } else if (!motion.receiving || now - motion.lastMovement >= FALLBACK_DELAY_NANOS) {
            return;
        }

        helper.deltaX = motion.dx;
        helper.deltaY = motion.dy;
        motion.dx = motion.dy = 0;
    }

    private static final class Motion {
        boolean discardPending = true;
        boolean pending;
        boolean receiving;
        long lastMovement;
        int dx;
        int dy;
    }
}
