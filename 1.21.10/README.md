# FreeLook for Minecraft 1.21.10

Client-side Fabric mod. Press Left Alt to activate freelook (Hold or Toggle mode). The FreeLook menu is on M. Choose First Person, Second Person (camera facing your character), or Third Person (camera behind your character). Freelook hides the first-person hand and smoothly pulls the camera out and back in for third-person modes. The settings screen is also available from the FreeLook config button in Mod Menu.

## Build
Install JDK 21. From this folder run `./gradlew build` (Windows: `gradlew.bat build`). The distributable is `build/libs/freelook-1.0.0.jar`.

## Install
Install Fabric Loader for Minecraft 1.21.10 and Fabric API for 1.21.10, launch once, then put the built jar in the instance's `mods` folder. Install the matching Mod Menu version to open settings from its config button.

Settings are stored in `config/freelook.properties`.

License: MIT (see LICENSE).

