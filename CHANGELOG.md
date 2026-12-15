# Changelog

All notable changes to the **Point-to-Point Portals** (`pointportals`) mod will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

---

## [0.3.0] - 2026-12-15

### Changed

- Ported to **Minecraft 26.4**: Fabric Loader bumped to 0.20.1, Fabric API to `0.169.4+26.4` and Fabric Loom to 1.19.7.
- Replaced the removed `SoundType` with the 26.4 data-driven `BlockSoundSets.STONE` for the Teleporter's stone sounds.
- Moved the Teleporter renderer into the new client registry via `Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ...)`.
- Updated the portal guide's default keys to `InputConstants` (the LWJGL/GLFW bindings are no longer on the client classpath) and the renderer to the new `PoseStack.rotate`/`rotateDegrees`.
- Updated APIs renamed or removed in 26.4: `getUpdateTag(HolderGetter.Provider)`, the three-argument `MapDecorationType`, `Math.clamp` in place of `Mth.clamp`, and the `BlockSoundCollection`-based amethyst hit sound.
- Regenerated data assets for the 26.4 pack formats (data pack 129, resource pack 104): recipe advancements now declare `recipes`, loot tables inline `condition` and use integer `rolls`.
- Hardened the cross-dimension GameTests: the tick-2 arrival assertions now poll for up to 40 ticks instead of failing when a lagging test server delays the arrival, removing the intermittent failures seen under load.
- All **41 server GameTests pass** on Minecraft 26.4 with the packaged 0.3.0 mod.

---

## [0.2.2] - 2026-11-28

### Added

- A rebindable in-game portal guide, opened with K by default, shows the installed version, release date, release notes and instructions for pairing, travel, unlinking and mapping in all five supported languages.
- On the first entry into a world, a one-time notification shows the assigned shortcut or explains where to assign one.
- The guide offers two oval orientations. The default faces the viewer, and the fixed mode aligns the oval east–west. The client saves the choice for future sessions.

---

## [0.2.1] - 2026-11-27

### Added

- Register a Teleporter on a filled vanilla map by using the map on the pad. The custom icon reuses the existing portal label and appears on held and framed maps.
- Copies share live markers. Enlarged maps retain markers within their new area. Locked maps preserve the icons and labels present at the time of locking.
- Sneak and use a held map while looking into the air to see pairs with both endpoints mapped. Pair details work across dimensions and can be read while the twin's chunk is unloaded.
- Screenshots in the README show the held map and its pair details.

### Validation

- The server suite covers registration, duplicate clicks, map bounds, cartography table operations and cross-dimensional pairs. The real-client test checks held and framed markers, the pair details screen, renames, removal and persistence after reopening the world.

---

## [0.2.0] - 2026-11-27

### Added

- Give each Teleporter its own label using a name tag renamed at an anvil. Labels accept one line of up to 24 characters and can be set immediately after placement. Use another renamed tag to edit the text or a plain tag to clear it. Tags are reusable.
- Glowing cyan letters with a violet outline follow the upper rim while the pad is linked and powered. The pad keeps its label across power loss, unlinking and world reloads.
- Label feedback is available in English, Italian, Spanish, French and German.

### Validation

- A server GameTest covers labeling before pairing, persistence, independent endpoints, activation, replacement, length validation and clearing. The client regression compares a labeled oval with a bare oval and checks label visibility after power loss and unlinking.

---

## [0.1.2] - 2026-11-14

### Added
- Client-side oval above linked, powered Teleporters using the live animated vanilla Nether portal sprite and its native opacity, framed by a violet/cyan border and vanilla portal particles. The vertical plane faces the viewer, renders within 32 blocks and disappears when power or the link is lost.
- Opt-in graphical regression (`runPortalClientTest`) in an isolated client world, with screenshots and checks for animation and activation/deactivation.

### Changed
- Linked, unpowered pads retain the pre-oval active appearance, level-12 light, portal particles and ambient sound. The oval and transport still require Redstone.
- Updated gameplay documentation and included real-client active/standby screenshots. Recipes, exclusive pairing, cross-dimension transport and cooldowns remain unchanged.

### Validation
- The server regression suite contains 38 tests. The separate real-client test checks the Nether-textured surface, cyan border, animation, level-12 light in linked states and oval disappearance without power or a link. Additional camera-angle, occlusion and many-portal performance checks remain manual.

---

## [0.1.0] - 2026-11-14

### Added
- Complete Italian (`it_it`), Spanish (`es_es`), French (`fr_fr`) and German (`de_de`) translations for item names, tooltips and gameplay messages, generated alongside English.
- Original transparent 32×32 Phase Tuner texture with an obsidian grip, copper mount, violet crystal and redstone inset.
- Original copper-and-obsidian Teleporter textures: nine 32×32 faces covering inactive, standby and active states, with matching inventory appearance.
- Three server interaction regression tests covering the Phase Tuner through the normal player interaction dispatcher in Survival/Creative and offhand dispatch.
- Illustrated crafting recipes using actual game/mod textures, artwork previews and scripts to regenerate documentation images.

### Fixed
- Right-clicking a Teleporter with the Phase Tuner now reaches the tool's pairing interaction instead of being consumed by the block's status message.
- Corrected the README's Phase Tuner recipe description: amethyst shard above an Ender Pearl above a Blaze Rod.

### Changed
- Updated gameplay, localization, artwork and regression documentation for 0.1.0. Recipes, exclusive bidirectional links, Redstone requirements and cooldown behavior are unchanged.
- Regression suite now contains 38 tests. Real-client visual/gameplay checks remain separate; intermittent tick-2 cross-dimension arrival assertions observed during development are documented.

---

## [0.0.11] - 2026-11-13

### Changed
- Lowered the minimum Fabric Loader to 0.19.5, keeping Minecraft 26.2 as the development target. Compile and test against Fabric API `0.159.0+26.2` and declare API >= 0.159.0 as the minimum instead of an unrestricted dependency.
- Verified 35/35 GameTests and packaged-mod initialization, world startup and clean shutdown on a dedicated server with Minecraft 26.2, Loader 0.19.5 and Fabric API `0.159.0+26.2`. Published 0.0.10 and older JARs retain their original requirements.

---

## [0.0.10] - 2026-11-13

### Added
- Lightweight tag-triggered GitHub release workflow: Java 25 packaging only, version/changelog/branch validation, checked JARs and SHA-256 checksums, draft upload before publication, and RC support. No Actions runs on branch pushes and no tests or benchmarks in the release job.
- Release JAR filenames include the mod version, Minecraft version and Fabric loader type (for example `pointportals-0.0.10-mc26.2-fabric.jar`); tags remain plain `vMAJOR.MINOR.PATCH`.
- Isolated, opt-in loading benchmark with fresh worlds, loaded/unloaded/new-target fixtures, serial and burst workloads, completed vanilla tick timings and validated JFR/operation CSV summaries. Checks reciprocal pairing, stale-target recovery, arrival identity/position/rotation, cooldown and target release after ticket expiry.
- First three-repeat stress campaign: 1,440 verified operations, 3,423 completed tick samples and 36 successful target-release checks. Published the summary and attribution limits in `docs/loading-performance-results.md`; ordinary build still passes 35/35 GameTests.
- JFR events for explicit synchronous portal chunk resolution, enabled by an active recording, with operation, dimension, chunk coordinates, initial loaded state and completion status.
- Opt-in Loom recording via `-PportalProfile`, PowerShell percentile/CSV summaries and a loading-performance protocol. Dedicated-server confirmation at normal 20 TPS pacing remains pending.

### Changed
- Bumped the mod version to 0.0.10 and pinned Fabric Loom to 1.19.4.
- Aligned development and gameplay documentation with Java 25, Minecraft 26.2, official Mojang mappings, deferred unloaded-twin reconciliation and the implemented cooldown behavior.

---

## [0.0.9] - 2026-11-13

### Added
- **Step 4 - Players and End travel** (`702dc87`): two entity transfers between Overworld and End and four ServerPlayer transfers between Overworld/Nether and Overworld/End.
- Verify exact arrival position, rotation, UUID, player identity and unique registration, cooldown, immediate-return refusal, and reciprocal links.
- Full build verified with **35/35 GameTests**. Player connections are simulated; real-client dimension acknowledgement and feedback remain manual checks.

---

## [0.0.8] - 2026-11-13

### Added
- **Step 3 - Cross-dimension tuner interactions** (`7318be8`): three tests invoke the real item interaction in Overworld and Nether for pairing/unlinking, occupied-destination rejection, and destroyed-source selection recovery.
- Verify reciprocal links, independent Redstone state, selection consumption or preservation, and fixture cleanup.
- Full build verified with **29/29 GameTests**.

---

## [0.0.7] - 2026-11-13

### Added
- **Step 2 - Unloaded chunks and ticket expiry** (`e67aa16`): tests prove real remote chunk unload, retain links without loading the twin, and reconcile a surviving twin after source destruction and reload.
- Verify entity arrival followed by actual destination chunk unload after the temporary portal ticket expires, without recreating the ticket during link verification.
- Full build verified with **26/26 GameTests**.

---

## [0.0.6] - 2026-11-13

### Added
- **Step 1 - Persistence and existing regression baseline** (`9cc95b2`): four tests use the actual BlockEntity and ItemStack save/load APIs, covering reciprocal destinations, unlinked portals, missing or malformed data, nonexistent dimensions, BlockState reconciliation, and tuner Data Components.
- Nine tuner tests cover real item interactions, exclusive pairing, occupied endpoints, stale selections, cancellation, and unlinking.
- Cross-dimension fixture assertions query the destination after two ticks and clean up entities and portals in both levels.
- Full build verified with **24/24 GameTests**. An actual world shutdown/restart remains a separate manual check.

### Fixed
- Transfers use vanilla's expiring portal arrival ticket to keep an idle destination active temporarily, without permanent chunk forcing.
- Included the preceding portal safety baseline (`f42f11b`): full arrival-volume collision/hazard and border checks, stale-reference protection, inconsistent-state recovery, distributed link verification, absolute rotation, portable Java 25 builds, and server GameTest integration.

---

## [0.0.5] - 2026-11-13

### Added
- **Fabric Data Generation Pipeline (Iteration 4)**:
  - Implemented `PointPortalsDataGenerator` registering five specialized data providers via Fabric's Data Generation subsystem.
  - Implemented `PointPortalsModelProvider`: programmatic generation of `blockstates/teleporter.json` mapping all 4 state permutations of `LINKED` and `POWERED`, block models (`teleporter_inactive`, `teleporter_standby`, `teleporter_active`), item models, and modern Minecraft 26.2 client item definitions (`items/teleporter.json`, `items/tuner.json`).
  - Implemented `PointPortalsRecipeProvider`: programmatic generation of balanced shaped crafting recipes for 2x Teleporter Blocks (Obsidian, Copper Ingot, Redstone, Eye of Ender) and Phase Tuner (Amethyst Shard, Ender Pearl, Blaze Rod), with automatic recipe advancement triggers.
  - Implemented `PointPortalsBlockLootTableProvider`: programmatic block drop self table for `TeleporterBlock` with explosion survival conditions.
  - Implemented `PointPortalsBlockTagProvider`: programmatic tag definitions adding `pointportals:teleporter` to `minecraft:mineable/pickaxe` and `minecraft:needs_iron_tool`.
  - Implemented `PointPortalsEnglishLangProvider`: programmatic authoritative localization provider generating complete English translations for blocks, items, tooltips, action bar HUD messages, and status inspect strings.
  - Configured `build.gradle` copy tasks with `DuplicatesStrategy.EXCLUDE` for resource bundling and added `.cache/` to `.gitignore`.

---

## [0.0.4] - 2026-11-12

### Added
- **Cross-Dimensional Teleportation & Anti-Loop Safeguards (Iteration 3)**:
  - Implemented cross-dimensional teleportation via `entity.teleportTo` in `TeleporterBlockEntity`.
  - Implemented anti-loop ping-pong protection using native `portalCooldown`: applies 60 ticks (3 seconds) cooldown on departure, and continuously resets cooldown to 40 ticks while standing on the destination teleporter, preventing unwanted return teleportation until the entity steps off.
  - Implemented immediate stepping activation via `TeleporterBlock.stepOn` and continuous standing detection via `serverTick` with AABB bounding box collision.
  - Added obstruction and hazard verification: verifies destination `standPos` and `headPos` for full-block collisions, `Blocks.LAVA`, `Blocks.FIRE`, and `Blocks.SOUL_FIRE`.
  - Added audio and visual effects: `SoundEvents.ENDERMAN_TELEPORT` and portal particles on departure/arrival, with `SoundEvents.DISPENSER_FAIL` and action-bar notification when obstructed.
  - Added passenger and vehicle safeguards: disallows teleportation for riding passengers or vehicles with riders to prevent entity desynchronization across dimensions.
  - Audited and certified by dedicated `qa-build-verifier` subagent with full scorecard approval.

---

## [0.0.3] - 2026-11-12

### Added
- **BlockEntity & Synchronization Mechanics (Iteration 2)**:
  - Registered `pointportals:teleporter` (`BlockEntityType<TeleporterBlockEntity>`) in `ModBlockEntities`.
  - Implemented `TeleporterBlockEntity` with modern `ValueInput` and `ValueOutput` NBT persistence and `ClientboundBlockEntityDataPacket` client synchronization.
  - Implemented chunk-unload safe destruction lifecycle: replaced generic `setRemoved()` hook with `preRemoveSideEffects()`, ensuring chunk unloading never unlinks twin portals.
  - Implemented self-healing bidirectional link verification (`verifyAndSyncLink()`) ensuring strict 1-to-1 reciprocity and automatic unlinking if a twin portal is destroyed, replaced, or desynchronized.
  - Added periodic server tick (`serverTick`) on `TeleporterBlock` every 40 ticks (2 seconds) to audit link integrity.
  - Implemented dynamic Redstone power detection (`neighborChanged` & `onPlace`) with audio feedback (`beacon.activate` / `beacon.deactivate`).
  - Added Redstone Comparator analog output signal support: `0` when unlinked, `7` when in standby, and `15` when fully powered/active.
  - Added client-side visual particles and ambient sound loop (`animateTick`) displaying rising portal particles when active and faint enchantment glimmers in standby.
  - Added right-click teleporter status inspection (`useWithoutItem`) providing action-bar feedback on pairing status and target coordinates.
  - Enhanced `TunerItem` to safely load target chunk on pairing completion, resolving link failures for distant or cross-dimension portals.
  - Added English localization keys for portal status messages in `en_us.json`.

---

## [0.0.2] - 2026-11-12

### Added
- **Core Registries & Data Components (Iteration 1)**:
  - Registered `pointportals:portal_target` (`DataComponentType<PortalTarget>`) storing dimension `ResourceKey<Level>` and `BlockPos` with full Codec and StreamCodec serialization.
  - Implemented `PortalTarget` implementing `TooltipProvider` for dynamic item inspection.
  - Registered `pointportals:teleporter` (`TeleporterBlock`) with `LINKED` and `POWERED` blockstates and dynamic light emission (0, 3, or 12).
  - Registered `pointportals:tuner` (`TunerItem`) featuring first-node capture, self-link rejection, shift-right-click memory clearing, visual foil enchantment glow when armed, and action-bar feedback.
  - Registered `BlockItem` for the teleporter with block description prefix support.
  - Added mod blocks and items to vanilla `FUNCTIONAL_BLOCKS` and `TOOLS_AND_UTILITIES` Creative Tabs via Fabric `CreativeModeTabEvents`.
  - Added full English in-game localization entries in `en_us.json`.

---

## [0.0.1] - 2026-11-12

### Added
- **Project Scaffolding**:
  - Initialized Fabric mod environment targeting Minecraft 26.2+ on Java 25.
  - Configured Gradle 9.8 toolchain with Fabric Loom 1.19.4 and Fabric API `0.161.0+26.2`.
  - Configured official Mojang mappings and split client/common source sets.
  - Established base package structure under `com.project.pointportals`.
- **Mod Entrypoints**:
  - Common entrypoint: `PointPortals` (`ModInitializer`).
  - Client entrypoint: `PointPortalsClient` (`ClientModInitializer`).
  - DataGen entrypoint: `PointPortalsDataGenerator` (`DataGeneratorEntrypoint`).
  - Fabric mod metadata (`fabric.mod.json`) with mod ID `pointportals`.
- **Local Agentic Governance**:
  - Root agent constitution (`AGENTS.md`) outlining architectural axioms, technical standards, and the 4-phase Iterative Refinement Pattern.
  - Local sub-agent profiles: `fabric-architect`, `datagen-asset-specialist`, and `qa-build-verifier`.
  - Local execution skills: `iterative-fabric-feature`, `fabric-datagen-pipeline`, and `portal-link-integrity-audit`.
- **Documentation & VCS**:
  - English `README.md` detailing gameplay design, mechanics, recipes, and build instructions.
  - Git version control initialization, remote GitHub repository setup, and MIT License.
