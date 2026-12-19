# Legacy Kill Engine

**370 client-side kill animations for Minecraft Java Edition on Fabric**

[Download the latest release](https://github.com/testmaster7/Legacy-Kill-Engine/releases/latest) · [Discord](https://discord.gg/1989xcpvp) · [Report an issue](https://github.com/testmaster7/Legacy-Kill-Engine/issues)

Made by **testmaster7**. Code and translations by testmaster7.

## Install

1. Pick the one JAR that matches your exact Minecraft version. Remove any older copy of Legacy Kill Engine.
2. Install Fabric Loader and the matching Fabric API. Place the JAR in your client’s `mods` folder.
3. Open the settings with **Right Shift** or install Mod Menu and open **Mods → Legacy Kill Engine → Configure**.
4. Enter a world, select an animation and click Preview. Click a star or right-click an animation to save it. The key opens your favorites first.

The 6.1.0 update adds 20 original spell, trap and stone tablet sequences inspired by classic card duels. Find them at **351–370**, on pages **30–31**. Existing selections from 6.0 keep their numbers. The effects use procedural geometry. No franchise artwork or character models are included.

English is the default. Use the language button to select Spanish, French, German, Japanese or Russian. Preferences are saved in `config/legacy-kill-engine.properties`. Economy mode reduces detail and limits simultaneous effects. Some sequences contain bright flashes.

Nearby enemies includes visible opponents killed by others. My last hit uses client damage events and can miss indirect kills such as crystal explosions. The mod does not change damage, reach or server behavior.

## Fabric downloads · 6.1.0

[Watch the 20 new effects (MP4)](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-duelos.mp4) · [Search all 370 animations (download HTML and open locally)](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-catalogo.html) · [SHA-256](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/SHA256SUMS.txt)

**Descarga solo el JAR de tu versión exacta.** Instala Fabric y Fabric API. Abre el menú con Shift derecho o desde Mod Menu. Los efectos nuevos ocupan los números 351 a 370.

| Minecraft Java | Java | Fabric client |
| --- | --- | --- |
| 1.21 | 21 | [Download 1.21](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.jar) |
| 1.21.1 | 21 | [Download 1.21.1](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.1.jar) |
| 1.21.2 | 21 | [Download 1.21.2](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.2.jar) |
| 1.21.3 | 21 | [Download 1.21.3](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.3.jar) |
| 1.21.4 | 21 | [Download 1.21.4](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.4.jar) |
| 1.21.5 | 21 | [Download 1.21.5](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.5.jar) |
| 1.21.6 | 21 | [Download 1.21.6](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.6.jar) |
| 1.21.7 | 21 | [Download 1.21.7](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.7.jar) |
| 1.21.8 | 21 | [Download 1.21.8](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.8.jar) |
| 1.21.9 | 21 | [Download 1.21.9](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.9.jar) |
| 1.21.10 | 21 | [Download 1.21.10](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.10.jar) |
| 1.21.11 | 21 | [Download 1.21.11](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc1.21.11.jar) |
| 26.1 | 25 | [Download 26.1](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc26.1.jar) |
| 26.1.1 | 25 | [Download 26.1.1](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc26.1.1.jar) |
| 26.1.2 | 25 | [Download 26.1.2](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc26.1.2.jar) |
| 26.2 | 25 | [Download 26.2](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc26.2.jar) |
| 26.3 | 25 | [Download 26.3](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc26.3.jar) |
| 26.4 | 25 | [Download 26.4](https://github.com/testmaster7/Legacy-Kill-Engine/releases/download/v6.1.0/Legacy-Kill-Engine-6.1.0-mc26.4.jar) |

## Verification

All 18 builds were compiled separately and exercised in local Minecraft worlds. Each ran at least one new preview. The video covers all 20 additions in 1.21.11. Automated checks sampled 370 animation geometries in standard and economy modes and checked the six language packs. Geometry signatures measure differences in generated vertices and cannot assess artistic quality. Multiplayer kill attribution, shader compatibility and frame rates on players’ hardware remain unverified.

See [per-version preview IDs and hashes](checks/results.json).

## Build from source

The root project targets 1.21.11 with Java 21. Run `bash gradlew build`, then `python3 checks/verify.py build/libs/legacy-kill-engine-6.1.0+1.21.11.jar`. For the other clients, use a fresh output directory and the matching adapter.

* [1.21 through 1.21.4](ports/classic/README.md)
* [1.21.5 through 1.21.10](ports/mid/mid.md)
* [26.1 through 26.2](ports/spring/BUILD.md)
* [26.3 and 26.4](ports/fall/README.md)
