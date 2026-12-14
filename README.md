# Book Scroll

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/book-scroll-renewed)
[![Modrinth](https://img.shields.io/badge/Modrinth-1bd96a?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/book-scroll-enc)

Book Scroll brings [Better Client](https://github.com/pynickle/Better-Client)'s book controls to a standalone client-side mod. Scroll up to go back or down to go forward while reading or editing a book. Hold Ctrl to move five pages at a time by default. Scrolling stops at the last page, so editing never adds extra pages by accident.

## Installation and configuration

Install the JAR for your Minecraft version and loader on the client. Fabric also requires [Fabric API](https://modrinth.com/mod/fabric-api). Servers need no changes.

Edit `config/book_scroll/client.json` while Minecraft is closed to change `ctrlSpeedMultiplier` (1–10) or `enablePageTurnSound` (default on). Install [YACL](https://modrinth.com/mod/yacl) and [Mod Menu](https://modrinth.com/mod/modmenu) to configure the mod in game on Fabric.

## Supported versions

| Minecraft | Branch | Java | Gradle | Loaders |
| --- | --- | --- | --- | --- |
| 26.4 | master | 25 | 9.9.3 | Fabric, NeoForge |
| 26.1.2 | mc-26.1.2 | 25 | 9.9.3 | Fabric, NeoForge |
| 1.21.1 | mc-1.21.1 | 21 | 8.14.8 | Fabric, NeoForge |

## Development

Check out the branch for your Minecraft version and set `JAVA_HOME` to the matching JDK. The Architectury build combines the shared code in `common` with each loader's entry point and resources.

    ./gradlew :common:test :fabric:build :neoforge:build

Find the production JARs in `fabric/build/libs` and `neoforge/build/libs`. Release tooling uses `bun install --frozen-lockfile` and semantic-release.

## License

[GNU Affero General Public License v3.0](LICENSE)
