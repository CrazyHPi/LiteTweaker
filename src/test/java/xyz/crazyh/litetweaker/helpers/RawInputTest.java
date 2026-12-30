package xyz.crazyh.litetweaker.helpers;

import net.java.games.input.Component;
import net.java.games.input.Controller;
import net.java.games.input.Event;
import net.java.games.input.Mouse;
import net.java.games.input.Rumbler;
import net.minecraft.util.MouseHelper;
import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class RawInputTest {
    private final MouseHelper helper = new MouseHelper();

    @Test
    public void sumsEveryReportAcrossRatesAndFrameRates() throws Exception {
        SyntheticRawMouse device = new SyntheticRawMouse();
        RawInput input = new RawInput(device.mouse);
        long now = 0;
        input.read(helper, now);
        input.poll();

        for (int hz : new int[]{250, 500, 1000, 2000, 4000, 8000}) {
            for (int fps : new int[]{30, 60, 144, 360}) {
                int reports = 0;
                for (int frame = 1; frame <= fps; frame++) {
                    int count = frame * hz / fps - reports;
                    for (int n = 0; n < count; n++) {
                        device.move(2, -1);
                        if ((n + 1) % 8 == 0) {
                            input.poll();
                        }
                    }
                    input.poll();
                    reports += count;
                    now += TimeUnit.SECONDS.toNanos(1) / fps;
                    helper.deltaX = helper.deltaY = 99;
                    input.read(helper, now);
                    String label = hz + " Hz at " + fps + " FPS, frame " + frame;
                    assertEquals(label, 2 * count, helper.deltaX);
                    assertEquals(label, count, helper.deltaY);
                }
            }
        }
    }

    @Test
    public void preservesVanillaMotionWhenNoDeviceIsAvailable() throws InterruptedException {
        RawInput input = new RawInput();
        helper.deltaX = 5;
        helper.deltaY = -3;
        input.read(helper, 0);
        input.poll();
        input.read(helper, 1);
        assertEquals(5, helper.deltaX);
        assertEquals(-3, helper.deltaY);
    }

    @Test
    public void discardsQueuedMotionAndAcceptsVerticalMovement() throws Exception {
        SyntheticRawMouse device = new SyntheticRawMouse();
        RawInput input = new RawInput(device.mouse);
        device.move(1000, 1000);
        input.read(helper, 0);
        input.poll();
        assertEquals(0, helper.deltaX);
        assertEquals(0, helper.deltaY);

        device.move(0, 4);
        input.poll();
        device.move(0, -1);
        input.poll();
        input.read(helper, 1);
        assertEquals(0, helper.deltaX);
        assertEquals(-3, helper.deltaY);

        input.discardMotion();
        device.move(500, 200);
        helper.deltaX = helper.deltaY = 0;
        input.read(helper, 2);
        input.poll();
        device.move(2, 0);
        input.poll();
        input.read(helper, 3);
        assertEquals(2, helper.deltaX);
        assertEquals(0, helper.deltaY);
    }

    @Test
    public void toleratesEmptyFramesAndFallsBackWhenReportsStop() throws Exception {
        SyntheticRawMouse device = new SyntheticRawMouse();
        RawInput input = new RawInput(device.mouse);
        input.read(helper, 0);
        input.poll();
        device.move(3, 1);
        input.poll();
        input.read(helper, 1);
        helper.deltaX = 7;
        input.read(helper, TimeUnit.MILLISECONDS.toNanos(2));
        assertEquals(0, helper.deltaX);
        assertEquals(0, helper.deltaY);

        helper.deltaX = 8;
        helper.deltaY = 9;
        input.read(helper, TimeUnit.MILLISECONDS.toNanos(150));
        assertEquals(8, helper.deltaX);
        assertEquals(9, helper.deltaY);

        device.move(-2, 3);
        input.poll();
        input.read(helper, TimeUnit.MILLISECONDS.toNanos(151));
        assertEquals(-2, helper.deltaX);
        assertEquals(-3, helper.deltaY);
    }

    @Test
    public void handlesMouseChangesAndLongFrames() throws Exception {
        SyntheticRawMouse first = new SyntheticRawMouse();
        SyntheticRawMouse second = new SyntheticRawMouse();
        RawInput input = new RawInput(first.mouse, second.mouse);
        input.read(helper, 0);
        input.poll();
        first.move(1, -2);
        input.poll();
        input.read(helper, 1);
        assertEquals(1, helper.deltaX);
        assertEquals(2, helper.deltaY);

        // 200 ms at 8000 Hz.
        for (int n = 0; n < 1600; n++) {
            second.move(-1, 2);
            if ((n + 1) % 8 == 0) {
                input.poll();
            }
        }
        input.read(helper, TimeUnit.MILLISECONDS.toNanos(200));
        assertEquals(-1600, helper.deltaX);
        assertEquals(-3200, helper.deltaY);
    }

    @Test(timeout = 5000)
    public void slowPollDoesNotBlockFramesOrPublishAcrossReset() throws Exception {
        SyntheticRawMouse device = new SyntheticRawMouse();
        Semaphore entered = new Semaphore(0);
        Semaphore resume = new Semaphore(0);
        Mouse slow = new Mouse("slow", new Component[0], new Controller[0], new Rumbler[0]) {
            @Override
            public boolean poll() {
                entered.release();
                try {
                    resume.acquire();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return false;
            }

            @Override
            protected boolean getNextDeviceEvent(Event event) {
                return false;
            }
        };
        RawInput input = new RawInput(device.mouse, slow);
        Thread worker = new Thread(() -> {
            try {
                input.pollLoop();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.setDaemon(true);
        worker.start();
        try {
            input.read(helper, 0);
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS)); // Initial drain
            device.move(4, -2);
            resume.release();
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS));
            device.move(100, 200);
            resume.release();
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS)); // Second move still in flight

            input.read(helper, 1);
            assertEquals(4, helper.deltaX);
            assertEquals(2, helper.deltaY);
            input.read(helper, 2);
            assertEquals(0, helper.deltaX);
            assertEquals(0, helper.deltaY);

            input.discardMotion();
            input.read(helper, 3);
            resume.release();
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS));
            input.read(helper, 4);
            assertEquals(0, helper.deltaX);
            assertEquals(0, helper.deltaY);

            input.discardMotion();
            resume.release();
            assertFalse(entered.tryAcquire(50, TimeUnit.MILLISECONDS));
            input.read(helper, 5);
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS));
            device.move(7, 3);
            resume.release();
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS));
            resume.release();
            assertTrue(entered.tryAcquire(1, TimeUnit.SECONDS));
            input.read(helper, 6);
            assertEquals(7, helper.deltaX);
            assertEquals(-3, helper.deltaY);
        } finally {
            worker.interrupt();
            worker.join(1000);
            assertFalse(worker.isAlive());
        }
    }

    // JInput's Windows classes are package-private in a sealed jar. Construct their real
    // queues without loading native libraries, registering a window or using physical input.
    private static final class SyntheticRawMouse {
        private final Object device;
        private final Method addMouseEvent;
        private final Mouse mouse;

        SyntheticRawMouse() throws ReflectiveOperationException {
            Class<?> rawDevice = Class.forName("net.java.games.input.RawDevice");
            Class<?> queue = Class.forName("net.java.games.input.RawInputEventQueue");
            Class<?> info = Class.forName("net.java.games.input.RawMouseInfo");
            Class<?> setup = Class.forName("net.java.games.input.SetupAPIDevice");

            device = constructor(rawDevice, queue, long.class, int.class).newInstance(null, 1L, 0);
            Object mouseInfo = constructor(info, rawDevice, int.class, int.class, int.class).newInstance(device, 0, 3, 0);
            Object descriptor = constructor(setup, String.class, String.class).newInstance("test", "test mouse");
            Method create = info.getMethod("createControllerFromDevice", rawDevice, setup);
            create.setAccessible(true);
            mouse = (Mouse) create.invoke(mouseInfo, device, descriptor);

            addMouseEvent = rawDevice.getMethod("addMouseEvent", long.class, int.class, int.class,
                    int.class, long.class, long.class, long.class, long.class);
            addMouseEvent.setAccessible(true);
        }

        private static Constructor<?> constructor(Class<?> type, Class<?>... parameters) throws NoSuchMethodException {
            Constructor<?> constructor = type.getDeclaredConstructor(parameters);
            constructor.setAccessible(true);
            return constructor;
        }

        void move(int x, int y) throws ReflectiveOperationException {
            addMouseEvent.invoke(device, 0L, 0, 0, 0, 0L, x, y, 0L);
        }
    }
}
