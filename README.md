# FreeLook

**By MineBoost** · Client-side Fabric mod · Mod ID: `freelook`

FreeLook lets you look around without turning your character. It supports Minecraft **1.21 through 1.21.11**. Each Minecraft version has its own independent project folder and matching build.

## Features

- Hold or toggle Freelook activation.
- First Person, Second Person (front-facing), and Third Person (behind the player) camera perspectives.
- Smooth camera zoom animation for third-person perspectives.
- Hides the first-person hand while Freelook is active.
- Keeps player movement and server-side state unchanged.
- Disabled Servers list in the settings screen.
- Settings screen available with the menu key or through Mod Menu.

## Default controls

- **Left Alt** — Activate Freelook
- **M** — Open FreeLook settings

Both keybinds can be changed in Minecraft’s Controls menu.

## Install

1. Install Fabric Loader for your Minecraft version.
2. Install [Fabric API](https://modrinth.com/mod/fabric-api) for the same version.
3. Download the FreeLook jar matching your exact Minecraft version from the project’s release files.
4. Put the jar in that instance’s `mods` folder and launch Minecraft.
5. [Mod Menu](https://modrinth.com/mod/modmenu) is optional; install it to open FreeLook settings from its config button.

## Build from source

Each version folder is a separate Gradle project. Use JDK 21, open the folder for the Minecraft version you want, and run:

```powershell
.\gradlew.bat build
```

The jar is created in that version folder’s `build/libs/` directory. Build with the matching folder, such as `1.21.2`, for a Minecraft 1.21.2 jar.

Supported Minecraft versions:

`1.21`, `1.21.1`, `1.21.2`, `1.21.3`, `1.21.4`, `1.21.5`, `1.21.6`, `1.21.7`, `1.21.8`, `1.21.9`, `1.21.10`, `1.21.11`

## AI-assisted development

AI assistance was used to generate substantial portions of the source code and project documentation. The project author provided the requirements and directed revisions and testing.

## Links

- [Source code and website](https://github.com/shirjeelexe/Freelook-)
- [Report an issue](https://github.com/shirjeelexe/Freelook-/issues)
- [MIT License](LICENSE)

## License

FreeLook is distributed under the MIT License. See [LICENSE](LICENSE).