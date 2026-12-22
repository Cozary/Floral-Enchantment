# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [NeoForge 1.4.0 | Fabric 1.5.0 | Forge 1.8.0] - 2026-12-22

### Changed
- Ported to Minecraft 26.4.1.

## [NeoForge 1.4.0 | Fabric 1.5.0 | Forge 1.8.0] - 2026-12-22

### Added
- Added JEI integration on Fabric and NeoForge with vine harvesting info.

### Fixed
- Restored `randomTick` on `LargeSunflowerPot` so it transforms into `DancingSunflower` when a nearby Jukebox is playing a record.
- Fixed Mossy Stone Brick recipes using `minecraft:cobblestone` instead of `minecraft:stone_bricks`,
- Fixed Pink Petals Bush recipe using `minecraft:pink_tulip` instead of `minecraft:pink_petals`.
- Fixed Spanish (`es_es`) localization typo for `large_double_pink_tulip_pot`.
- Fixed `LargeEyeblossomPot` and `LargeDoubleEyeblossomPot` open variants sharing the closed variant ID and loot table so each variant drops its corresponding pot.

## [NeoForge 1.3.0 | Fabric 1.4.0 | Forge 1.7.0] - 2026-10-30

- Ported to Minecraft 26.3.

### Added
- Floral vines can now be sheared with shears to stop them from spreading.

### Fixed
- Fixed being unable to place flowers in Large Pots on Fabric (#10).
- Fixed Large Pot holding animation in third person.
- Fixed Large Pot model display and centering in third person.
- Fixed Large Pot model display in first person.

## [NeoForge 1.2.0 | Fabric 1.3.0 | Forge 1.6.0] - 2026-08-24

### Changed
- Ported to Minecraft 26.2.

## [NeoForge 1.2.0 | Fabric 1.3.0 | Forge 1.6.0] - 2026-08-22

### Added
- Added Golden Dandelion variant blocks and items:
  - Golden Dandelion Vine
  - Golden Dandelion Mossy Cobblestone
  - Golden Dandelion Mossy Stone Brick
  - Golden Dandelion Vine Bush
  - Large Golden Dandelion Pot
  - Large Double Golden Dandelion Pot
  - Golden Dandelion Floral Basket
- Added recipes, tags, blockstates, models, and loot tables for Golden Dandelion variants.
- Added English (`en_us`) and Spanish (`es_es`) localizations for Golden Dandelion variants.
