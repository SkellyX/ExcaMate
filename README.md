# ExcaMate

ExcaMate is an efficient Fabric mining companion that lets you vein mine ores, branch mine tunnels, and excavate 3x3x3 areas much faster, with optional auto-pickup for drops and direct XP collection.

## ExcaMate 1.5.0 for Minecraft 26.4

ExcaMate 1.5.0 supports Minecraft Java Edition 26.4 (Deep Freeze). Minecraft 26.3 players can use [ExcaMate 1.4.1](https://github.com/SkellyX/ExcaMate/releases/tag/v1.4.1). See the [changelog](CHANGELOG.md) for the full list of changes.

### Deep Freeze blocks

- **Pickaxe:** Calcite pillars, slabs, stairs and walls, polished calcite and polished calcite brick sets, packed ice bricks and their slab, stair and wall variants, chiseled packed ice, chiseled soulshale, and ice crystals.
- **Shovel:** Snow bricks and their slab, stair and wall variants.
- **Brittle ice:** Add `minecraft:brittle_ice` to the extra vein mine allowlist. Use a pickaxe with Silk Touch to collect the block.
- **Safety:** ExcaMate skips icicles and skips automated mining of blocks that support attached icicles or ice crystals.

### Auto-Replant Crops

ExcaMate can now automatically replant crops after harvesting them.

To use it, hold the seeds or crop you want to replant in your off-hand before harvesting and harvest while holding down the excavate keybind.

Supported crops:

- Wheat
- Carrots
- Potatoes
- Beetroot
- Nether wart
- Torchflowers
- Pitcher plants

Auto-replanting can be turned off in ExcaMate's settings.

### Additional Vein-Mineable Blocks

#### Mining & Stone

Pickaxe:

- Sandstone and its variants
- Tuff
- Calcite
- Dripstone
- Cinnabar, polished cinnabar, cinnabar bricks, and their variants
- Sulfur, potent sulfur, polished sulfur, sulfur bricks, and their variants
- Sulfur spikes
- Blackstone
- Blackstone slabs, stairs and walls
- Chiseled blackstone
- Gilded blackstone

#### Overworld Wood

Axe:

- Pale oak wood and its supported building variants
- Poplar wood and its supported building variants

#### The Nether

Pickaxe:

- Netherrack
- Magma blocks
- Nether brick blocks
- Basalt
- Polished basalt
- Smooth basalt
- Bone blocks

Axe:

- Crimson stems and wood
- Warped stems and wood
- Mushroom blocks

Shovel:

- Crimson nylium
- Warped nylium

Crimson and warped wood now behave like normal overworld wood when using ExcaMate.

#### The End

Pickaxe:

- End stone
- End stone bricks
- Purpur blocks
- Purpur pillars
- Crying obsidian

Axe:

- Chorus plants

Chorus flowers are left to fall naturally after the supporting plant is removed.

#### Deep Dark

Hoe:

- Sculk
- Sculk catalysts
- Sculk sensors
- Sculk shriekers

#### Farming & Plants

Hoe:

- Crops
- Sugar cane
- Cactus
- Kelp
- Bamboo
- Vines
- Other supported tall plants

Sword:

- Bamboo can also be vein-mined with a sword, matching normal Minecraft tool behaviour.

#### Soil & Terrain

Shovel:

- Soul sand
- Soul soil
- Mud
- Snow

### Behaviour Changes

- Chests, barrels, furnaces and other storage or utility blocks are no longer vein-mined by default.
- These blocks can still be added manually through ExcaMate's settings if you specifically want them included.
- Only vanilla Minecraft blocks are included by default.
- Blocks added by other mods can still be added manually through the settings.

### Configuration Improvements

- Added the Auto-Replant Crops option to the in-game configuration screen.
- Added clearer text and tooltip information for the new setting.
- Added internal configuration versioning to make future config migrations safer.
- Removed an old migration rule that could potentially overwrite a user's deliberately chosen block-limit settings.
- Existing Deepstash configuration migration support has been preserved.

### Mod Compatibility Improvements

- Mod Menu is now fully optional.
- Cloth Config is now fully optional.
- ExcaMate can run on dedicated servers without either Mod Menu or Cloth Config installed.

## Features

- Hold-to-activate mining, no toggle state.
- Three mining modes: Vein, Branch, and Excavate.
- Tool-aware mining:
  - Pickaxes: stone and ores.
  - Axes: logs and wood.
  - Shovels: dirt, sand, gravel, clay, and similar shovel blocks.
  - Shears: explicitly allow-listed blocks in Minecraft's shear-speed tags, including wool and leaves.
- Smart durability handling so ExcaMate stops before breaking your tool.
- Supports Unbreaking.
- Respects Silk Touch and Fortune.
- Uses Minecraft's block-interaction range for normal veins and disconnected ore nodes.
- Broadcasts vanilla destruction sounds and particles for extra mined blocks.
- Optional direct XP collection.
- Optional item auto-pickup.
- Optional auto-torch placement in Branch mode when torches are in your off-hand.
- Optional automatic crop replanting using seeds or crops in your off-hand.
- Configurable block limits per mode.
- Configurable allowlists and blocklists for mass mining and auto-pickup.
- JSON configuration and optional in-game configuration through Mod Menu and Cloth Config.
- Safety checks for protected or special blocks.

## Controls

- Hold the ExcaMate mining key to activate the selected mining mode.
- Press the cycle mode key to switch between Vein, Branch, and Excavate.
- Keybinds can be changed in Minecraft's Controls menu under the ExcaMate category.

## Mining Modes

**Vein**

Mines connected valid blocks of the same type. Ideal for ores, logs, and loose materials.

**Branch**

Creates a clean 1-wide, 2-tall tunnel in front of you. Perfect for branch mining.

**Excavate**

Mines a 3x3x3 volume based on the block side you mine. The excavation extends inward from the targeted face and is great for clearing larger spaces quickly.

## Auto-Pickup and XP

ExcaMate can automatically collect drops and XP during ExcaMate mining, keeping your inventory tidy and reducing clutter.

**Item Auto-Pickup**

Mined drops go directly into your inventory when possible. If your inventory is full, remaining items drop into the world normally. With ExcaMate active, empty-hand breaks of bamboo, sugar cane, cactus, and kelp can collect both the first drop and drops from the resulting vanilla collapse. Extra blocks broken by ExcaMate still require an eligible tool.

**Direct XP Collection**

XP can be awarded instantly without spawning XP orbs, making mining smoother and reducing orb clutter.

Both features are configurable in-game when Mod Menu and Cloth Config are installed, or in `config/excamate.json`.

## Configuration

With Mod Menu and Cloth Config installed, open **Mods**, select **ExcaMate**, then click **Configure**. You can also edit `config/excamate.json` directly.

The configuration includes:

- **General**
  - Auto-pickup drops
  - Direct XP collection
  - Auto torch placement in Branch mode
  - Automatically replant crops
  - Default mining mode
- **Block Limits**
  - Vein max blocks: default `12`
  - Branch max blocks: default `16`
  - Excavate max blocks: default `27`
- **Block Lists**
  - Extra vein mine allowlist
  - Vein mine blocklist
  - Auto-pickup blocklist

Block lists use a searchable block selector, so you can search for blocks like `obsidian`, `hay block`, or `gravel` without typing full block IDs manually.

Block limits count the first block you break manually and each extra block ExcaMate breaks. Excavate defaults to `27`, which allows a full 3x3x3 excavation where all blocks are valid. Plants that collapse through vanilla support updates can drop additional items.

`extraVeinMineAllowList` adds extra blocks ExcaMate can mass-mine on top of its normal supported blocks. `veinMineBlockList` prevents listed blocks from being mass-mined.

When `autoPickup` is enabled, ExcaMate tries to pick up drops from every block it successfully mines. `autoPickupBlockList` prevents drops from specific source blocks, such as `minecraft:gravel`, from being inserted into your inventory.

Blocklists override default support and extra allowlists. Adding a block to `extraVeinMineAllowList` does not bypass tool or harvest rules, so ExcaMate still requires the correct tool category and vanilla-compatible mining behavior.

You can still edit `config/excamate.json` manually if preferred. New config files use these defaults:

```json
{
  "configVersion": 1,
  "autoPickup": true,
  "autoCollectXp": true,
  "autoTorchInBranchMode": true,
  "autoReplantCrops": true,
  "veinMaxBlocks": 12,
  "branchMaxBlocks": 16,
  "excaMateMaxBlocks": 27,
  "defaultMode": "VEIN",
  "extraVeinMineAllowList": [],
  "veinMineBlockList": [],
  "autoPickupBlockList": []
}
```

## Requirements

- Minecraft Java Edition `26.4`
- Fabric Loader `0.20.1` or newer
- Fabric API `0.169.3+26.4` or a newer build compatible with Minecraft 26.4
- Java `25` or newer
- Optional client settings screen using Mod Menu `22.0.0-rc.1` and Cloth Config `26.4.162`. JSON configuration is also available.


## License

This project is licensed under the MIT License.
