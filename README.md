# Silver Economy

A Minecraft Forge mod that adds silver as a currency: ore to mine, ingots to smelt and coins to trade with.

For Minecraft 1.20.1 and Forge 47.

## Installation

1. Download the ready-made `.jar` file from the [latest release](https://github.com/yumin-huang/silver-1.20.1/releases/latest). There is nothing to build.
2. Put it in the `mods` folder.
3. On a multiplayer server, install it on both the server and every client.

Silver only appears in chunks generated after the mod is installed.

## Items

Silver has no use other than as money. It cannot be made into tools or armor.

| From | To | How |
|---|---|---|
| 1 raw silver | 1 silver ingot | Furnace (200 ticks) or blast furnace (100 ticks), 1.0 XP |
| 1 silver ingot | 8 silver coins | Crafting |
| 8 silver coins | 1 silver ingot | Crafting |
| 9 silver ingots | 1 silver block | Crafting |
| 1 silver block | 9 silver ingots | Crafting |

Mining the ore takes a diamond pickaxe or better and drops 1 raw silver. Silk Touch drops the ore itself, and Fortune has no effect.

## Ore generation

| Setting | Default |
|---|---|
| Biomes | All Overworld biomes (`#minecraft:is_overworld`) |
| Height distribution | Triangular, Y -58 to -8, peak at Y -33 |
| Attempts per chunk | 3 |
| Vein size | 3 |
| Air exposure discard chance | 0.95 |
| Replaces | `#minecraft:stone_ore_replaceables` and `#minecraft:deepslate_ore_replaceables` |

Vein size is the same setting vanilla ores use, not an exact number of blocks. With the default values, a test in solid deepslate gave about 1.4 ore blocks per chunk. At these heights almost all of it is deepslate silver ore.

## Configuration

The file is `config/silver-common.toml`, created the first time the game starts. On a multiplayer server, only the server's file is used. Changes only affect newly generated chunks.

| Option | Default | Range | Meaning |
|---|---|---|---|
| `enabled` | `true` | | Generate silver ore |
| `veinsPerChunk` | `3` | 0–256 | Attempts per chunk |
| `veinSize` | `3` | 1–64 | Vein size |
| `minY` | `-58` | -2032–2031 | Lowest height |
| `maxY` | `-8` | -2032–2031 | Highest height |
| `airExposureDiscardChance` | `0.95` | 0.0–1.0 | Chance to skip an ore block that touches air |

## Changelog

What changed in each version is listed in [CHANGELOG.md](CHANGELOG.md).

## For developers

Only needed if you want to change the code. To play, use the download above.

With JDK 17 installed, run `./gradlew build`. The `.jar` file is saved in `build/libs`.

## License

You may download this mod and use it in your own games and servers. All other rights reserved.
