# Fantasy Feudalism Building

Standalone Java 21 project for Minecraft 1.21.1 and NeoForge 21.1.267.
Open this directory as a Gradle project in IntelliJ IDEA and set the Gradle JVM to JDK 21.

| Task | Windows | Linux or macOS |
| --- | --- | --- |
| Build | `gradlew.bat build` | `./gradlew build` |
| Launch client | `gradlew.bat runClient` | `./gradlew runClient` |
| Launch server | `gradlew.bat runServer` | `./gradlew runServer` |

The output is `build/libs/fantasy_feudalism-1.2.18-neoforge-1.21.1.jar`.
Replace the old JAR on the client and server. Both versions use the mod ID
`fantasy_feudalism`, so install only one copy.

Reinforced stone keeps its finish through all three damage stages. Mossy
bricks use the original eroded texture. The plain version uses the same
pattern with green pixels converted to stone gray. Gabbro and Trachyte
use their cracked patterns with subtle extra fractures. Run
`./gradlew generateErodedBricks` to preview them under `build/generated/erosion`.

## Rain and moss

Direct rain can turn exposed bricks, stairs, slabs and walls mossy. A later
rain check can cover the top with moss. This applies to the 26 masonry
variants with matching mossy finishes and their generated vertical slabs.
Rain cannot crack, repair or destroy blocks. Snow, dry weather, roofs
(including glass), and blocks immediately above the surface prevent growth.

In `config/fantasy_feudalism-server.toml`, set `enabled = false` under
`[rainMoss]` to stop new growth without changing existing moss.

```toml
[rainMoss]
enabled = true
mossOneIn = 70
mossyTopOneIn = 352
```

On first startup, 1.2.14 updates the previous default pair (200 and 1000)
automatically. Other pairs and the enabled setting are preserved.

Each eligible vanilla precipitation check rolls once. Higher numbers make
growth rarer. At the default random tick speed of 3 and 20 ticks per second,
an individual exposed block averages about 4 hours of active rainfall to
grow moss and another 20 hours for a mossy top. Dry and unloaded time do
not count. These are averages, not fixed timers.

## Progressive brick damage

Only this mod's reinforced stone, Trachyte and Gabbro bricks participate,
including their mossy variants, stairs, slabs and walls. Raw stone and
other mods' blocks keep their normal behavior.

Vertical Slabs Everywhere 1.0.1 is optional. Its reinforced vertical slabs
follow the same damage stages as their horizontal counterparts, including
mossy and mossy-top finishes. Facing and waterlogging carry over. If a
required stage is missing, earlier stages in that path are left alone.

A listed projectile has a 12.5% chance to advance the struck block one stage
from intact to cracked, cracked to eroded, or eroded to destroyed.
Destruction from a direct hit drops no block. Players can still mine the blocks.

When the projectile causes a block-damaging explosion, each surrounding
brick rolls independently at 5%. This includes the 26 neighbors of the
impact and any additional bricks in the blast's affected block list.
The direct target is excluded from splash. Explosions cannot destroy eroded bricks.
Each projectile gets one roll per block per game tick, shared across direct
and splash damage. A failed roll also counts.

TNT and TNT minecarts use the same 5% splash chance for each supported
brick in Minecraft's blast list. Each detonation can advance a brick by at
most one stage. A missed roll leaves it intact, and eroded bricks survive.
TNT uses no direct-hit roll. Other blocks retain normal blast behavior.

The server config is `config/fantasy_feudalism-server.toml`. A world's
`serverconfig` directory can override it. The defaults are shown below.

```toml
[brickDamage]
projectiles = ["supplementaries:cannonball"]
directPercent = 25
splashPercent = 10
chanceMultiplier = 0.5
```

Starting in 1.2.12, the multiplier halves both base percentages, including
custom rates in existing worlds. This applies to every stage, including
the direct hit that breaks an eroded block. Set `chanceMultiplier = 1.0`
to use the configured percentages without scaling.

Add projectile entity IDs to the list, for example
`["supplementaries:cannonball", "minecraft:arrow"]`. Supplementaries is
optional. Other mods must fire NeoForge's projectile impact event and
attribute explosions to the projectile for splash damage to work.

Run `./gradlew -PbrickTests runGameTestServer` to test the stage mappings
and impacts. To exercise actual cannonball collisions, put Supplementaries
and Moonlight in `run-tests/mods` before running the tests.

## Dark Gravel

Starting in 1.2.4, new Overworld chunks split vanilla's 14 underground gravel
placement attempts evenly between normal gravel and Dark Gravel. Each gets
seven attempts at vein size 33 across the full build height. Veins form
separately, so the exact block counts vary with terrain. This replaces the
extra Dark Gravel deposits from 1.2.3. Existing chunks, riverbeds and
surface gravel are unchanged.

## Gabbro

Starting in 1.2.2, newly generated Overworld chunks get five placement attempts
per chunk. Vein origins are uniformly distributed from Y -64 through Y 16,
with a vein size of 40. Gabbro can replace stone and deepslate.
Existing chunks are unchanged.

## Compatibility checks

Before upgrading a live world, load a backup with existing builds and inventories.

- Check stair corners, wall connections, slabs, gravel carpets and the facing of existing jars.
- Place small and large jar groups repeatedly. Each group has an even chance of appearing filled. Check the hitboxes after rotation.
- Check titanium tool mining, durability and repair, armor appearance, crafting, drops and creative tab order.
- Compare dark gravel and trachyte in newly generated chunks with the same seed and world settings.

## Source layout

The original workspace and release provided the models, textures, shapes and gameplay settings.
The registries live in `init`. Shared block properties are in `block/Masonry.java`.
Individual decorations keep their own collision shapes. The titanium tool tiers intentionally
use different harvest restrictions. The original unbreakable masonry variants are preserved.
