# Project Design

Architecture reference for the Point-to-Point Portals mod: core design rules,
code map, data generation pipeline and development workflow. User-facing
gameplay is documented in the root [`README.md`](../README.md); current status
and roadmap are in [`status.md`](status.md).

## Target platform & toolchain

- **Minecraft:** Java Edition 26.4+
- **Mod Loader:** Fabric Loader >= 0.20.1; Fabric API >= 0.169.4
- **Toolchain:** Java 25, Gradle 9.x, Fabric Loom 1.19.7, official Mojang mappings
- **Base package:** `com.project.pointportals`
- **Mod ID:** `pointportals`
- Effective versions are pinned in [`gradle.properties`](../gradle.properties).

## Core design rules

- **Strict 1-to-1 exclusive pairing:** every `TeleporterBlock` links to exactly
  one twin. No networks, hubs or 1-to-many configurations. If A links to B,
  B must link back to A (mutual reciprocity).
- **Dual block state mechanic:** `LINKED` and `POWERED` BooleanProperties
  produce three visual/mechanical states — inactive (unlinked), standby
  (linked, unpowered: retains the pre-oval active appearance) and active
  (linked and powered: animated Nether-portal oval plus transport).
- **Redstone dependency:** continuous Redstone power is required to stay
  active; losing power instantly reverts the portal to standby.
- **Deferred reconciliation:** periodic 40-tick checks never load remote
  chunks; tuner interactions and transport attempts may resolve chunks
  synchronously and discard missing or non-reciprocal references.
- **Anti-loop safeguards:** entities receive a departure cooldown that is
  refreshed while standing on the destination pad; there is no configurable
  sneak-based activation.

## Code map

- `TeleporterBlock` — block states, Redstone wiring (`neighborChanged`,
  `onPlace`), activation (`stepOn`), particles, comparator output and inspection.
- `TeleporterBlockEntity` — reciprocity, reconciliation, transport and
  cooldowns; persistence via `saveAdditional(ValueOutput)` /
  `loadAdditional(ValueInput)`; removal cleanup via `preRemoveSideEffects`
  (never unlinks on chunk unload).
- `TunerItem` — selection and pairing interactions using
  `DataComponentType<PortalTarget>`; no legacy `ItemStack` NBT.
- `registry/` — registries via `Registry.register` and `BuiltInRegistries`.
- `diagnostics/PortalChunkLoads` — JFR events for explicit synchronous chunk
  resolutions (see [`loading-performance.md`](loading-performance.md)).

## Data generation & assets

- `FabricDataGenerator` generates blockstate variants (all four `linked` /
  `powered` combinations), block and item models, recipes, loot tables, tags
  and localization for **five languages**: `en_us`, `it_it`, `es_es`,
  `fr_fr`, `de_de`.
- Original 32×32 textures: nine Teleporter faces covering inactive, standby
  and active states; a transparent Phase Tuner sprite (source artwork in
  [`artwork/`](artwork/README.md)).
- Run `./gradlew runDatagen` whenever assets or recipe/data definitions change.
- Never add Yarn mappings.

## Development workflow

Development follows the **iterative refinement pattern**
(Plan → Implement → Verify → Refine) described in the agent constitution
[`AGENTS.md`](../AGENTS.md). Local agent profiles and execution SOPs live in
[`.agents/`](../.agents/).

Standard commands:

```bash
./gradlew genSources   # Decompile Minecraft sources for IDE navigation
./gradlew build        # Compile and run the server GameTests
./gradlew runGameTest  # Run only the gameplay suite
./gradlew runDatagen   # Regenerate assets and data
./gradlew runClient / runServer
```