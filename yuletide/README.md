# Yuletide (Fabric, Minecraft 1.21.11)

Client-side Christmas makeover:

* **Title screen** – falling snow, blinking light garland, candy-cane wordmark, countdown badge
* **HUD** – garland along the top and a "days until Christmas" badge (hidden with F1 / F3)
* **World snow** – snowflake particles around you whenever you're under open sky (visual only)

## Build

Requires JDK 21.

    gradle wrapper --gradle-version 9.2.0   # once, if there is no ./gradlew yet
    ./gradlew build

The jar is in `build/libs/` (use the one without `-sources`). Drop it in your
`mods` folder together with Fabric API.

## If the build complains

Minecraft 1.21.11 is the last obfuscated release and Yarn names move between builds.
Check `gradle.properties` against https://fabricmc.net/develop/ first. The calls most
likely to need a tweak are `drawTexture(...)` (TitleScreenDecor), `addParticleClient(...)`
(WorldSnow) and `getDebugHud().shouldShowDebugHud()` (ChristmasHud).

## Tweaking

* Snow density / area: constants at the top of `WorldSnow`
* Colours: `Christmas`
* Wordmark: `assets/yuletide/textures/gui/wordmark.png` (512x128)
