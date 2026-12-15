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

The config file is `config/telescope.json5`. With [YACL](https://modrinth.com/mod/yacl) installed, it can also be changed in-game.

## Dependencies

- Fabric only: [Fabric API](https://modrinth.com/mod/fabric-api)
- [S-Lib](https://modrinth.com/mod/s-lib) 4.1.1 or newer
- **Optional:** [YACL](https://modrinth.com/mod/yacl) for the in-game config screen
- **Optional, Fabric only:** [Mod Menu](https://modrinth.com/mod/modmenu) for the config button

## Versions

| Minecraft       | Fabric | Forge | NeoForge |
|-----------------|--------|-------|----------|
| 1.20 - 1.20.1   | Yes    | Yes   |          |
| 1.20.2 - 1.20.3 | Yes    |       |          |
| 1.20.4 - 26.3   | Yes    |       | Yes      |

Source code is on [GitHub](https://github.com/Stalemated/telescope).
