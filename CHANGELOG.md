# Changelog

## 1.5.0 for Minecraft 26.4

### Compatibility

- Updated to Minecraft Java Edition 26.4 (Deep Freeze), Fabric Loader 0.20.1, and Fabric API 0.169.3+26.4.
- Updated optional in-game settings dependencies to Mod Menu 22.0.0-rc.1 and Cloth Config 26.4.162.
- Updated the build to Fabric Loom 1.19.7 and Gradle 9.8.0. Java 25 remains the minimum.

### Mining

- Added 23 blocks to the default mining list, including the new calcite, packed ice brick, and snow brick variants, chiseled soulshale, and ice crystals.
- Brittle ice is available through the extra vein mine allowlist. Use a pickaxe with Silk Touch to collect it.
- Excluded icicles from mass mining and protected blocks that support attached icicles or ice crystals from automated breaks.

### Auto-pickup

- The auto-pickup blocklist now checks each drop's source block, including in mixed mining batches.
- Cascading plant drops are attributed to the mining action that caused the collapse. Nearby unrelated item entities stay on the ground, even if they contain identical items.
- Empty-hand mining can collect the initial and cascading drops from bamboo, sugar cane, cactus, and kelp while ExcaMate is active. Automated extra breaks still require an eligible tool.
- The client sends changes to the activation key state before a block attack, so instant breaks such as bamboo with a sword can use the current state.

### Known limitations

- Cascade attribution is kept in memory. If a scheduled block tick is recreated after a chunk unload or server restart, its drops follow vanilla behavior.
- The configured mining limit covers the manual break and ExcaMate's extra breaks. Vanilla plant collapses can produce additional drops.
- On a dedicated server, mining and pickup settings come from the server's configuration. The client settings screen edits the local configuration.

## 1.4.1 for Minecraft 26.3

See the [1.4.1 release notes](https://github.com/SkellyX/ExcaMate/releases/tag/v1.4.1).
