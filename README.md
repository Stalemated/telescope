# Telescope

**Telescope** is a zoom mod with a smooth animation, scroll zoom, and extra features and settings to make the zoom work how you like it.

Client side only.

## Features

- **Zoom Key:** `Z` by default (you can change it in the controls, under Telescope). Hold it for a quick look, or tap it to keep the zoom on until you press it again. It can also be set to only hold or only toggle. A lot of mods, and for example, Xaero's Minimap, uses `Z` as a default key, so change one of the two if you have a mod like that installed.
- **Scroll to Zoom:** While zoomed, scroll to zoom further in or out instead of changing the hotbar slot.
- **Smooth Zoom:** Zooming in and zooming out each have their own speed and animation style.
- **Auto Focus:** Zooms in more on things far away and less on things up close, based on what you're looking at.
- **Far Sight:** While zoomed, mobs are shown from farther away, so you can actually see what you're zooming in on. On servers, it can only show mobs the server has already sent to you.
- **Mouse Sensitivity:** The mouse slows down while zoomed, so aiming feels the same as without zoom. The cinematic camera can also turn on with the zoom.
- **Extras:** Zoom your hand and held item too, and stop zooming when you take damage.

## Config

The config file is `config/telescope.json5`. With [YACL](https://github.com/isXander/YetAnotherConfigLib) installed, it can also be changed in-game.

| Key                    | Default            | Meaning                                                                                               |
|------------------------|--------------------|-------------------------------------------------------------------------------------------------------|
| `zoomMode`             | `"TAP_OR_HOLD"`    | `"HOLD"`, `"TOGGLE"` or `"TAP_OR_HOLD"`                                                               |
| `zoomAmount`           | `4.0`              | How many times closer the zoom gets (1.5-50). With Auto Focus, only used with nothing in sight        |
| `maxZoom`              | `20.0`             | The most you can zoom with the scroll wheel or Auto Focus (2-100)                                     |
| `autoFocus`            | `true`             | Zooms in more on things far away and less on things up close                                          |
| `focusDistance`        | `8.0`              | With Auto Focus, how many blocks away the target looks after zooming (2-32)                           |
| `zoomHand`             | `false`            | Zooms your hand and held item too                                                                     |
| `scrollZoom`           | `true`             | While zoomed, scrolling zooms instead of changing the hotbar slot                                     |
| `scrollStep`           | `25`               | How much each scroll zooms, in percent (5-100)                                                        |
| `rememberScrollZoom`   | `false`            | The next zoom starts where your last scroll left it. Auto Focus ignores it                            |
| `zoomInTime`           | `0.25`             | How many seconds zooming in takes (0-3)                                                               |
| `zoomInEasing`         | `"EASE_OUT_CUBIC"` | Animation style for zooming in                                                                        |
| `zoomOutTime`          | `0.2`              | How many seconds zooming out takes (0-3)                                                              |
| `zoomOutEasing`        | `"EASE_OUT_CUBIC"` | Animation style for zooming out                                                                       |
| `scrollTime`           | `0.1`              | How many seconds each scroll takes (0-1)                                                              |
| `sensitivityReduction` | `100`              | How much the mouse slows down while zoomed, in percent. At 100, aiming feels the same as without zoom |
| `cinematicCamera`      | `false`            | Turns on the cinematic camera while zoomed                                                            |
| `farSight`             | `true`             | While zoomed, shows mobs from farther away                                                            |
| `zoomOutWhenHurt`      | `false`            | Stops zooming when you take damage                                                                    |

The animation styles are `"LINEAR"`, or `"EASE_IN_"`, `"EASE_OUT_"` or `"EASE_IN_OUT_"` followed by `SINE`, `QUAD`, `CUBIC` or `EXPO`, for example `"EASE_IN_OUT_SINE"`.

## Dependencies

- Fabric only: [Fabric API](https://github.com/FabricMC/fabric)
- [S-Lib](https://github.com/Stalemated/s-lib) 4.1.1 or newer
- **Optional:** [YACL](https://github.com/isXander/YetAnotherConfigLib) for the in-game config screen
- **Optional, Fabric only:** [Mod Menu](https://github.com/TerraformersMC/ModMenu) for the config button

## Versions

Each file works on a range of Minecraft versions, shown at the end of its name (for example `1.0.0+1.20-1.20.4`). Find your Minecraft version on the left, and the file you need is the one under your loader.

| Minecraft        | Fabric         | Forge       | NeoForge       |
|------------------|----------------|-------------|----------------|
| 1.20 - 1.20.1    | 1.20-1.20.4    | 1.20-1.20.1 |                |
| 1.20.2 - 1.20.3  | 1.20-1.20.4    |             |                |
| 1.20.4           | 1.20-1.20.4    |             | 1.20.4         |
| 1.20.5 - 1.21.1  | 1.20.5-1.21.1  |             | 1.20.5-1.21.1  |
| 1.21.2 - 1.21.8  | 1.21.2-1.21.8  |             | 1.21.2-1.21.8  |
| 1.21.9 - 1.21.10 | 1.21.9-1.21.11 |             | 1.21.9-1.21.10 |
| 1.21.11          | 1.21.9-1.21.11 |             | 1.21.11        |
| 26.1 - 26.2      | 26.1-26.2      |             | 26.1-26.2      |
| 26.3             | 26.3           |             | 26.3           |

## Building

Building needs JDK 25 and S-Lib in your mavenLocal, or set `slibLocal=false` in `gradle.properties` to pull from Modrinth's Maven.

If going the first route, publish S-Lib first with `./gradlew publishToMavenLocal` in the [S-Lib repository](https://github.com/Stalemated/s-lib).

### Useful commands

The sources in git are written for `1.20.1-fabric`. To work on another node:

```bash
./gradlew "Set active project to 1.21.1-neoforge"
```

Go back before committing:

```bash
./gradlew "Reset active project"
```

Build and test every node, then collect the jars in `build/libs/<mod version>/`:

```bash
./gradlew build
```

```bash
./gradlew buildAndCollect
```

Run one node:

```bash
./gradlew :1.21.1-neoforge:runClient
```

## License

[MIT](LICENSE)
