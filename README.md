# Point-to-Point Portals (`mc-ppp`)

[![Minecraft](https://img.shields.io/badge/Minecraft-26.4%2B-brightgreen.svg)](https://www.minecraft.net/)
[![Fabric Loader](https://img.shields.io/badge/Fabric-0.20.1%2B-blue.svg)](https://fabricmc.net/)
[![Java](https://img.shields.io/badge/Java-25-orange.svg)](https://adoptium.net/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

**Point-to-Point Portals** is a Minecraft Fabric mod engineered to provide an immersive, balanced fast-travel mechanism deeply integrated with vanilla mechanics (Redstone automation and exploration).

Unlike traditional teleportation mods that rely on text menus or sprawling global networks, Point-to-Point Portals introduces physical blocks that form **strict, exclusive 1-to-1 pairs** (`Portal A <-> Portal B`). Each link acts as a dedicated bidirectional wormhole bridging distant coordinates or different dimensions, requiring continuous Redstone power to remain open.

---

## 🧩 Version Compatibility

Each mod JAR is built for **exactly one Minecraft version** and cannot be
moved to another: pick the release that matches your server.

| Mod version | Minecraft | Fabric Loader | Fabric API |
|---|---|---|---|
| **0.3.0** (current) | **26.4** | >= 0.20.1 | >= 0.169.4+26.4 |
| 0.0.1 – 0.2.2 | 26.2 | >= 0.19.5 | >= 0.159.0+26.2 |

Every new release adds a row here; the checklist that keeps this table in sync
lives in [`docs/release-process.md`](docs/release-process.md).

---

## 🌟 Key Features

The first time you enter a world, a notification shows the assigned key.
Press **K** in a world to open the portal guide in your game language. It includes
the installed version, release date, release highlights and instructions for pairing,
travel, unlinking and marking portals on maps. The guide and its controls are available
in English, Italian, Spanish, French and German. If K is already assigned, the guide tries keypad multiply,
then keypad divide. If all three are occupied, choose a key under **Options →
Controls → Key Binds → Point-to-Point Portals**. You can rebind it there at any time.

### 1. Dual-State Portal Block (`TeleporterBlock`)
Each portal block operates through three clear visual and mechanical states:
- **Inactive (Unlinked):** Freshly placed or unbound. The portal emits no light and does not teleport entities; POWERED still tracks Redstone.
- **Standby (Linked, Unpowered):** Retains the previous active pad's texture, level-12 light, portal particles and ambient sound. Teleportation and the oval remain disabled without Redstone.
- **Active (Linked & Powered):** Bound to an active twin **AND** supplied with a Redstone signal (`POWERED = true`). Fully opens with bright illumination, rune particles, and instant entity transport.

Active Teleporters also display a vertical oval using
the actual animated Nether portal texture, with its native colors and opacity.
It retains a violet/cyan outline and vanilla portal particles around the oval.
Use **Oval orientation** below the guide pages to switch between **Follow**
(the default, which faces the viewer) and **Fixed** (east–west on every pad).
The change takes effect immediately and the client saves it for future sessions.
The oval renders within 32 blocks. It vanishes without power or a link; stepping
onto the pad still triggers travel. This is a visual effect, not a view of the
destination, and does not require a physical portal frame or add collision.

Rename a name tag at an anvil, then right-click a pad with it to give it a single-line label of up to
24 characters. You can label either endpoint as soon as you place it. The glowing
letters follow its upper rim whenever it is linked and powered. Use another
renamed tag to replace the label or a plain tag to clear it. The tag is reusable.

![Active Teleporter with the glowing label “Miniere del Nord” following the upper rim.](docs/images/labeled-portal.png)

> **Link recovery:** Removal immediately unlinks a loaded reciprocal twin. If the twin is unloaded, reconciliation is deferred until both endpoints can be inspected. Periodic checks every 40 ticks do not load remote chunks; interactions and transport attempts can resolve them synchronously.

### 2. Exclusive 1-to-1 Linking Tool (`TunerItem` / Phase Tuner)
Pairing portals is intuitive and protected against accidental overwrites:
- **First Node Selection:** `Right-Click` on an unlinked portal to store its coordinates and dimension into the Phase Tuner using modern **Data Components**.
- **Circuit Closure:** `Right-Click` on a second unlinked portal to atomically create a mutual bidirectional link (`A <-> B`) and reset the tool.
- **Anti-Overwrite Protection:** Attempting to link a portal that is already bound is rejected with an in-game warning message.
- **Manual Disconnect:** With no stored selection, `Sneak + Right-Click` unlinks the clicked portal and its loaded reciprocal twin; an unloaded twin reconciles later. With a stored selection, the same gesture clears the tuner first.

### 3. Anti-Loop Teleportation Safeguards
To eliminate infinite ping-pong loops when arriving at a destination:
- Transported entities receive a 60-tick cooldown (3 seconds). Standing on the destination refreshes it to 40 ticks; step away and let it expire before returning.
- Activation is automatic when stepping onto a powered, linked pad.

### 4. Cross-Dimensional & Chunk Resilience
- Seamlessly bridges any vanilla or modded dimensions (`Overworld`, `The Nether`, `The End`).
- Periodic checks retain unloaded twins without loading them. Tuner interactions and transport resolve chunks synchronously; latency remains to be measured. See the [loading performance protocol](docs/loading-performance.md).

### 5. Original Textures & Languages
- Original 32×32 textures for the Phase Tuner and all three Teleporter states.
- English, Italian, Spanish, French and German names, tooltips and gameplay messages follow the language selected in the Minecraft client.

### 6. Portal Cartography

Right-click a Teleporter with a filled map that covers its location in the same dimension. The map shows a portal icon and the pad's label, including when displayed in an item frame.

![Filled map held in hand showing the Casa portal icon and label, with a copy displayed in the background.](docs/images/portal-map-held.png)

Copies share their markers. Enlarging a map keeps markers within the new area, and locking a map preserves its current icons and labels. Renaming or breaking a portal updates maps that are still editable.

Hold the map, sneak and right-click while looking into the air to see its linked portal pairs. Both endpoints must have been mapped. They can be on different maps or in different dimensions.

![Details opened from the held map showing the pair Casa and Miniera.](docs/images/portal-map-pair-details.png)

---

## 🛠️ Crafting Recipes

Progression is balanced around mid-game exploration (Nether travel and Amethyst Geodes):

### Teleporter Block (Produces 2 units)
Crafts a complete matching pair in one recipe:
- **Corners:** Obsidian (`minecraft:obsidian`)
- **Top / Bottom:** Copper Ingot (`minecraft:copper_ingot`)
- **Left / Right:** Redstone Dust (`minecraft:redstone`)
- **Center:** Eye of Ender (`minecraft:ender_eye`)

![Teleporter crafting recipe: four obsidian in the corners, copper ingots at top and bottom, redstone dust at left and right, and an Eye of Ender in the center; produces two Teleporters.](docs/images/crafting-teleporter.png)

### Phase Tuner (Linking Tool)
- **Top:** Amethyst Shard (`minecraft:amethyst_shard`)
- **Center:** Ender Pearl (`minecraft:ender_pearl`)
- **Handle:** Blaze Rod (`minecraft:blaze_rod`)

![Phase Tuner crafting recipe: an amethyst shard above an Ender Pearl above a Blaze Rod in the middle column; produces one Phase Tuner.](docs/images/crafting-tuner.png)

Recipe images use Minecraft textures and the mod's current item models. The Phase Tuner has an original texture with an obsidian grip, copper mount and violet crystal.
The Teleporter uses original copper-and-obsidian textures. Standby and active pads share the lit rune appearance; only active pads display the oval and allow travel.

---

## 🏗️ Technical Architecture & Standards

- **Target Platform:** Minecraft Java Edition 26.4+
- **Mod Loader:** Fabric Loader >= 0.20.1
- **Fabric API:** >= 0.169.4, using the build for Minecraft 26.4
- **Toolchain:** Gradle 9.8+, Fabric Loom 1.19.7+, Java 25; official Mojang mappings
- **Data Persistence:** Modern `DataComponentType` (strictly zero legacy NBT on ItemStacks).
- **Registries:** Built on standard Fabric API and Minecraft built-in registries.
- **Agent Governance:** Development follows the **Iterative Refinement Pattern** (`Plan -> Implement -> Verify -> Refine`). See [`AGENTS.md`](AGENTS.md).

---

## 🚀 Building & Developing

### Prerequisites
- **JDK 25** (e.g. [Eclipse Temurin 25 LTS](https://adoptium.net/)) configured in `JAVA_HOME`.
- Git.

Gradle uses a Java 25 toolchain. Set `JAVA_HOME` to a JDK 25 installation
before running the wrapper; Loom also requires Java 25 to run Gradle itself.
Keep machine-specific JDK paths in your user Gradle configuration, outside this repository.

The development baseline is Minecraft 26.4, Fabric Loader 0.20.1 and Fabric API
`0.169.4+26.4`. The current suite contains 41 server GameTests; dedicated-server
startup and clean shutdown are verified on this combination. The real-client
regression checks the oval's appearance, animation, label visibility and
activation states, plus map rendering, copies, pair details and persistence
across world reloads. Earlier Loader versions and Minecraft versions before
26.4 are not supported. See the [Version Compatibility](#-version-compatibility)
table for what each mod release requires.

### Common Gradle Commands

```bash
# Decompile and generate Minecraft source jars for IDE navigation
./gradlew genSources

# Compile and build the mod JAR
./gradlew build

# Run the server regression suite with optional JFR diagnostics
./gradlew runGameTest -PportalProfile

# Run the optional visual regression in a real client (requires a graphical session)
./gradlew runPortalClientTest

# Isolated automated loading benchmark (PowerShell; writes a fresh world/report)
./scripts/Run-LoadingBenchmark.ps1

# Run Fabric Data Generation pipeline (models, recipes, blockstates, lang)
./gradlew runDatagen

# Launch test client
./gradlew runClient

# Launch test dedicated server
./gradlew runServer
```

---

## Releases

The current project version is **0.3.0**. Publication starts after pushing
the matching version tag.

Release automation runs only when a `v*` tag is pushed. Pushes and pull requests
on `devel` and `main` do not start Actions. Tests and benchmarks are not run by
the release workflow; run the ordinary `./gradlew build` locally on the final
release commit before tagging it. Benchmarks remain a separate, manual task.

Details on the release steps, workflow behavior, packaged file names and
failure handling are documented in
[`docs/release-process.md`](docs/release-process.md).

## 📄 License
This project is licensed under the terms of the [MIT License](LICENSE).
