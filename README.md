# NEXUS Client — Minecraft 26.2

NEXUS is a client-side Fabric visual-client starter with a red/black ClickGUI. Press **Right Shift** to open it.

## Updated in 0.2.0
- Added category tabs based on the supplied reference: World & Light, Cosmetics, Player, HUD, Client, and Seasonal.
- Added the requested visual/cosmetic and information-HUD module entries.
- Added paging so the module list fits on screen.
- Removed higher-risk gameplay/visibility modules from the menu, including **Speed**, **Motion**, **FreeLook**, **Fullbright**, and **Zoom**.
- No movement boosts, combat automation, reach, aim assistance, packet manipulation, or anti-cheat bypasses.

## Important limitations
The module entries are currently **menu/configuration toggles**, not finished effects. The screenshot-inspired categories and labels are in place, but actual sky rendering, cosmetics, HUD drawing, Spotify integration, and other effects still need to be implemented individually.

DonutSMP's rules may restrict third-party clients or particular client modifications. This project does not claim that every remaining toggle is approved by DonutSMP. Use only features the server permits; ask its staff if unsure. Do not use movement-changing or visibility-advantage modules on the server.

## Requirements
- Minecraft Java 26.2
- Fabric Loader 0.19.3 or newer for 26.2
- Fabric API compatible with 26.2
- Java 25 JDK

## Build
1. Extract the ZIP.
2. Open the `NEXUS-Client-26.2` folder.
3. Double-click `build.bat`, or run `gradlew.bat build` in Command Prompt.
4. If the build succeeds, the JAR will be in `build\\libs\\`.

This source update has not been compiled or tested against a live 26.2 installation. If Gradle reports an API/version error, send me the complete error text and I can fix it.
