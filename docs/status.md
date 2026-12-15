# Development Status

Current state of the Point-to-Point Portals mod. Release-by-release history
lives in the root [`CHANGELOG.md`](../CHANGELOG.md); detailed regression
procedures are in [`portal-regression-checks.md`](portal-regression-checks.md).

## Baseline

- **Version:** 0.2.2 (defined in `gradle.properties`).
- **Target:** Minecraft Java Edition 26.2+, Fabric Loader >= 0.19.5, Fabric API >= 0.159.0.
- **Toolchain:** Java 25, Gradle 9.x, Fabric Loom 1.19.4, official Mojang mappings.

## Implemented

- **Exclusive pairing:** strict 1-to-1 mutual links (`A <-> B`) using
  `DataComponentType<PortalTarget>` for tuner selections, with anti-overwrite
  and self-link refusal.
- **Block states:** `LINKED` / `POWERED` BooleanProperties mapping to inactive,
  standby and active appearances; Redstone gates the oval and transport;
  transport requires a valid reciprocal twin.
- **Cross-dimensional transport:** arrival-volume safety checks (collisions,
  fire/lava, world border), temporary vanilla arrival ticket, 60-tick departure
  cooldown refreshed to 40 ticks while standing on the destination pad.
- **Client visuals:** animated Nether-portal oval with violet/cyan border and
  vanilla particles (0.1.2); persistent per-pad labels (0.2.0); portal
  cartography on vanilla maps with pair details (0.2.1); in-game guide with
  oval orientation options (0.2.2).
- **Data generation:** `FabricDataGenerator` produces blockstate variants,
  block/item models, recipes, loot tables, tags and five language files.
- **Automated testing:** the server suite currently contains **41 GameTests**
  covering persistence, tuning, unloaded chunks/tickets, players and End travel.

## Verified

- 1,440-operation loading benchmark (36 cells, 917 explicit `getChunk` calls
  over 5 ms); results, attribution limits and next experiment are documented in
  [`loading-performance-results.md`](loading-performance-results.md).
- Dedicated-server startup and clean shutdown with Minecraft 26.2, Loader 0.19.5
  and Fabric API 0.159.0+26.2 (0.0.11 packaged JAR).

## Remaining work

- **CI with Java 25 and empty-cache verification** — not yet implemented.
- **Dedicated-server confirmation at 20 TPS** per the
  [`loading-performance.md`](loading-performance.md) protocol, before choosing
  a definitive strategy for synchronous loading (limits, queueing or async).
- **Manual client checks** listed in
  [`portal-regression-checks.md`](portal-regression-checks.md): camera angles,
  occlusion, many-portal performance, real-client UI, language switching and
  dimension-change acknowledgement.
- **World restart persistence** remains a manual check: GameTests exercise the
  real serialization APIs but do not restart the server.