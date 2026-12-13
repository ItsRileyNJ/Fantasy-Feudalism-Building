# Fantasy Feudalism Building

Standalone Java 21 project for Minecraft 1.21.1 and NeoForge 21.1.268.
Open this directory as a Gradle project in IntelliJ IDEA and set the Gradle JVM to JDK 21.

| Task | Windows | Linux or macOS |
| --- | --- | --- |
| Build | `gradlew.bat build` | `./gradlew build` |
| Launch client | `gradlew.bat runClient` | `./gradlew runClient` |
| Launch server | `gradlew.bat runServer` | `./gradlew runServer` |

The output is `build/libs/fantasy_feudalism-1.2.4-neoforge-1.21.1.jar`.
Replace the old JAR on the client and server. Both versions use the mod ID
`fantasy_feudalism`, so install only one copy.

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
