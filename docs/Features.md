# Feature List

Press `End` to open LiteTweaker, or open its settings from Mod Menu if installed. You can bind a key to each toggle
in [Tweaks](#tweak-options) and [Disables](#disable-options). The [Hotkeys](#hotkeys) tab lists actions you can
trigger directly.

This guide groups settings with the features they control. Settings marked **Generic** are still on
the [Generic](#generic-options) tab in game. All toggles start off except **Fast Server List** and **Disable Realm
Button**.

LiteTweaker also restores the classic Minecraft window icon on platforms where Minecraft sets it. This is always on.

## Generic Options

### Additional Block Breaking Cooldown

Adds a pause between blocks you can break instantly. This helps you remove a single block without accidentally breaking
the one behind it.

- **Additional Block Breaking Cooldown Time** sets the delay in game ticks (default `2`, range `0–20`).

[Disable Block Breaking Cooldown](#disable-block-breaking-cooldown) clears this delay if both options are on.

### Auto Clear Ghost Block

Periodically asks the server to refresh blocks in a cube centered on you. It uses the same method as **Clear Ghost
Block (Left Click)** and may miss piston ghost blocks.

- **Auto Clear Ghost Block Interval** sets the time between passes in game ticks (default `100`, range `1–1,000`).
- **Clear Ghost Block Range** sets how many blocks to check in each direction (default `6`, range `1–10`). It applies
  to automatic clearing and both **Clear Ghost Block** hotkeys.

At the default range, each automatic or left-click pass covers 13 × 13 × 13 blocks and sends 2,197 packets in one
tick. Some servers may kick you for spamming. Lower the range to reduce the number of packets per pass.

### Auto Drop Container

Drops the entire contents of a supported container on the ground when you open it, then closes the window. This takes
priority over [Auto Fill Container](#auto-fill-container) for matching containers.

- **Auto Drop Container Type** defaults to **Shulker Box Only**. Select **All Valid Container** to include other
  supported containers.

### Auto Drop Inventory

Periodically drops whole stacks from your hotbar and main inventory. It skips the drop while an inventory or container
screen is open.

- **Auto Drop Inventory Interval** sets the delay in game ticks (default `100`, range `1–12,000`).
- **Item Drop List** also applies to the **Drop Inventory** hotkey. The default whitelist drops only stone
  (`minecraft:stone`). In blacklist mode, listed items are protected and everything else can be dropped.

### Auto Fill Container

When you open a supported container, LiteTweaker finds the item that occupies the most inventory slots and tries to move
all matching stacks into the container. If two items tie for first place, it moves neither. The window closes even if
nothing qualifies.

- **Auto Fill Container Limit** sets the threshold in stacks (default `3`, range `1–36`). With the default, you need at
  least four matching stacks, and all four are eligible to move.

### Auto Refresh Inventory

Periodically asks the server to resend your inventory. This can correct missing or misplaced items after rapid inventory
changes.

- **Auto Refresh Inventory Interval** sets the delay in game ticks (default `100`, range `1–1,000`).

### Background FPS Limit

Limits the frame rate while the game window is unfocused. The default `-1` leaves the frame rate unchanged. The setting
accepts values from `-1` to `999`.

### Custom Title

Sets the game window title. The default is `Minecraft 1.12.2`.

### Max Chat Height and Max Chat Width

These settings increase the size available to the chat window. The in-game chat sliders still control its displayed
size.

- **Max Chat Height** defaults to `180` (range `180–1,000`).
- **Max Chat Width** defaults to `280` (range `280–1,000`).

To keep more messages when scrolling back, use [Raise Chat History Limit](#raise-chat-history-limit).

## Tweak Options

### Always Render Barrier Model

Render barrier block with texture.

### Always Render Barrier Particles

Shows the floating barrier markers without requiring you to hold a barrier in Creative mode. You can enable the markers
independently of the block model.

### Always Render Structure Void Model

Render structure void with texture.

### Anvil Name Copy

Fills the anvil's rename field with text from your clipboard.

### Auto Fish

As you can guess, auto fish.

### Auto Respawn

Respawns you automatically when you die, skipping the death screen.

### Better F3+N Cycle

F3 + N cycle logic from 1.15+

### Client Invalid Block Entity Fix

Client world will skip invalid block entity ticking, may fix some wired render issue(i.e. optifine flicking b36 in chunks outside of client render distance).

### Client Time Override

Fixes the time of day you see in the game.

- **Generic → Client Time** selects the time in ticks (default `6000`, range `0–24000`). Use `6000` for noon or `18000`
  for midnight.

### Creative Extra Items

Adds some extra items to the end of the tabs in Creative inventory.

- The **Decoration Blocks** tab includes the dragon egg, grass path, farmland and both red and brown mushroom blocks.
- The **Redstone** tab includes the slime block, all three command block types, barrier, structure void, structure block
  and mob spawner.
- The **Transportation** tab includes the minecart with command block and firework rockets with flight durations 1, 2 and 3.
- The **Miscellaneous** tab includes the knowledge book.

### Creative No Clip

Lets you fly through blocks in Creative mode. This works in singleplayer and requires server support in multiplayer.

### Fake Night Vision

Renders the world at full night vision brightness without requiring a potion.

### Fast Server List

Skips Mojang's server blocklist check and the associated reverse DNS lookup when pinging or joining servers. Enabled by
default.

### Fence Jumper

Jump over fence/fencegate/wall.

### Mining Ghost Block Fix

Sends an extra right-click packet at the position of a block you just mined instantly if its hardness was above zero.
This can correct ghost blocks as you mine.

### New Note Block

1.13+ note block update, still not moveable.

### No Fall

Attempts to prevent fall damage when you fall more than two blocks. It does not apply while gliding with elytra, and
servers may still apply damage.

### Packet Delayer

Turn this on to queue digging, vehicle input, block interactions, item use and hotbar changes. Turn it off to send
the queued packets in order. Disconnecting discards the queue.

In 1.12.2, dropping items, swapping hands and releasing an item also use digging packets, so these actions wait too.

### Perimeter Wall Helper

Protects entire vertical columns from mining. Mark the top of each column along a pit's boundary with a listed block.

- **Generic → Perimeter Wall List** selects the marker blocks. The defaults are sandstone and netherrack.

### Pick More Blocks

Lets you use Pick Block to select huge mushroom blocks and mob spawners themselves.

### Place Ignore Entity

Placement in creative does not check for entity collision.

### Prevent Dig Blocks Below

Stops you from mining any block below your feet, including blocks off to the side. Sneak to override the restriction.

### Quick Block Swapper

Not very working, left+right click at the same time to replace block. For a single key binding, use **Swap Block**
in [Hotkeys](#hotkeys).

### Raw Input

On Windows, camera movement uses the mouse reports received since the previous frame. You can switch between
250 and 8,000 Hz without changing any settings in LiteTweaker. The game uses normal mouse input while Raw Input
starts or if it is unavailable. If you plug in a new mouse after Raw Input starts, restart the game to detect it.

### Reduced Boss Bar

Displays only the first boss bar when several bosses are active. To hide all bars,
use [Disable Boss Bar](#disable-boss-bar).

### Raise Chat History Limit

Increases the chat history limit from 100 to 23,333 lines.

### Raise Sound Channel

Increases the number of simultaneous sound channels from 28 to 1,024 for normal sounds and from 4 to 32 for streaming
audio. Changing the setting reloads the sound system.

### Reduce Sound Volume

If the same sound plays more than five times in a tick, the sixth and subsequent plays use 1% of their original volume.
The count resets each tick.

### Step Up

Walking assist, walk stright up a block. Disabled when sneaking.

- **Generic → Step Up Height** (`stepUpHeight`) sets how high you can step in blocks (default `1.125`, range `0.1–10`).

### Tab Ping Display

Shows each player's ping in milliseconds next to the connection icon in the Tab player list.

## Disable Options

### Disable Armor Stand Rendering

Disable Armor Stand Rendering

### Disable Beacon Beam

Disable Beacon Beam rendering

### Disable Block Breaking Cooldown

No 5gt delay between non-instant-breaking block and creative mode, including the delay set
by [Additional Block Breaking Cooldown](#additional-block-breaking-cooldown).

### Disable Block Hit

Prevents both mining and right-clicking protected blocks.

- **Generic → Block Hit List** defaults to a blacklist containing the dragon egg. Blacklist mode protects listed blocks.
  Whitelist mode allows interaction only with listed blocks.

### Disable Boss Bar

Hides all boss bars, even when [Reduced Boss Bar](#reduced-boss-bar) is enabled.

### Disable Command Block Console Spam

Suppresses command block output in the integrated server console.

### Disable Entity Hit

Prevents attacks on protected entity types. You can still right-click them.

- **Generic → Entity Hit List** defaults to a blacklist containing end crystals. Blacklist mode protects listed entity
  types. Whitelist mode allows attacks only on listed types.

### Disable Explosion Sound

Mutes the generic explosion sound (`entity.generic.explode`).

### Disable Pumpkin Overlay

Removes the pumpkin mask from your view while you wear a pumpkin.

### Disable Realm Button

Hides the Minecraft Realms button on the main menu. Enabled by default.

### Disable Slime Block Bounce

Stops you from bouncing when you land on slime blocks.

### Disable Slow Down

Prevents cobwebs, soul sand and item use from slowing your movement.

### Disable Sneak Slow Down

Lets you move at normal speed while sneaking.

### Disable Sounds

Mutes selected world sounds.

- **Generic → Disabled Sound List** selects the sounds to mute. The list starts empty, so enabling the toggle alone
  leaves all sounds audible.

### Disable Unknown Warnings

Suppresses the log warnings.
Currently suppressing:

- `Received passengers for unknown entity`
- `Skipping Entity with id`
- `Realms module missing`
- `Failed to load Realms module`

### Disable Vignetting

Removes the dark shading around the edges of the screen in low light.

### Disable In-Water Fov Change

Keeps your field of view from narrowing when your head goes underwater.

### Disable Wither Sound

Mutes the wither's ambient, spawning, shooting, block-breaking, hurt and death sounds.

## Hotkeys

Only **Open Config Gui** has a default binding. Assign the other keys in the Hotkeys tab. These actions work
independently of the automatic features.

| Action                          | What it does                                                                                                                                                           |
|---------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Clear Ghost Block (Left Click)  | Runs one [ghost block refresh](#auto-clear-ghost-block) around you. It can miss piston ghost blocks.                                                                   |
| Clear Ghost Block (Right Click) | Tries to empty your hands, right-clicks nearby blocks and restores your items. **Use with care.** A full inventory or server lag can cause accidental block placement. |
| Debug                           | Shown in this tab only in development builds. Does nothing by default.                                                                                                  |
| Drop Inventory                  | Drops matching stacks once using the [Item Drop List](#auto-drop-inventory). Close your inventory or container screen first.                                           |
| Open Config Gui                 | Opens LiteTweaker's configuration screen (default `End`).                                                                                                              |
| Refresh Inventory               | Asks the server to resend your inventory once.                                                                                                                         |
| Stop Elytra Flying              | Toggles your local elytra gliding state. The server may override the change.                                                                                           |
| Swap Block                      | In Creative mode, swaps the targeted block. When aiming at air, places a block from your main hand two blocks along your line of sight.                                |
| Tick Step N                     | Repeats your last `/tick step N` command. For example, after you send `/tick step 5`, each press sends `/tick step 5` again.                                           |
| Toggle Main Hand                | Switches your main hand between left and right.                                                                                                                        |
