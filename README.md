<div align="center">
<img src="docs/images/orbital-railgun-cover.png" alt="Illustration of a blue orbital beam striking a voxel landscape at dusk" width="100%">
<h1>Orbital Railgun</h1>
<p><strong>Call down an orbital strike in Minecraft Java Edition.</strong></p>
<p>NeoForge 21.1.x · Minecraft 1.21.1 · Java 21 · 15 languages</p>
<p><a href="https://www.curseforge.com/minecraft/mc-mods/orbital-railgun-neoforge-1-21-1">Download on CurseForge</a> · <a href="#survival-recipe">Survival recipe</a> · <a href="#configuration">Server configuration</a> · <a href="#build-from-source">Build from source</a></p>
</div>

A NeoForge port of [Mishkis’s Orbital Railgun](https://github.com/Mishkis/orbital-railgun), maintained by **Nxkoo**. Craft the railgun in Survival, lock onto a target and watch the strike pull in nearby entities before carving a crater. Server owners can set the cost in Forge Energy, make the railgun single-use, and block firing in selected dimensions.

## Install and play

1. Use **Minecraft Java Edition 1.21.1** with **NeoForge 21.1.x** and **Java 21**.
2. Install the [Orbital Railgun JAR](https://www.curseforge.com/minecraft/mc-mods/orbital-railgun-neoforge-1-21-1/files/all) and [GeckoLib 4.7 or later for NeoForge 1.21.1](https://www.curseforge.com/minecraft/mc-mods/geckolib) in your `mods` folder. For multiplayer, install both on the server and on each client.
3. Craft and equip the railgun. **Hold right-click to aim**, then **left-click to fire** once the aim has warmed up.

CurseForge hosts the published builds. To use the current source changes before the next release, [build the JAR locally](#build-from-source).

## Survival recipe

Use a crafting table and leave the bottom-right slot empty. The original pattern makes **one Orbital Railgun**.

| Left | Center | Right |
| :--- | :--- | :--- |
| Glass Pane | Netherite Ingot | Emerald |
| Nether Star | Block of Netherite | Netherite Ingot |
| Lapis Lazuli | Redstone Dust | — |

## What happens after you fire

The beam builds over the target. Nearby entities begin moving toward the impact site about 20 seconds in, and the strike lands around 35 seconds at a normal server tick rate. Water and lava within the affected area can be vaporized. Bedrock is on the default block blacklist.

> [!WARNING]
> Orbital strikes use bright flashes, fast-moving lights and chromatic aberration.

![In-game capture of the orbital strike moments before impact](docs/images/strike-pre-impact.png)

*Captured in NeoForge 1.21.1 with a 12-block strike radius and no external shaderpack.*

## Configuration

| File | Controls |
| :--- | :--- |
| `config/orbital_railgun-server.toml` | FE requirement, single-use mode and blocked dimensions. These settings sync to connected clients. A world can provide its own copy in its `serverconfig` directory. |
| `config/orbital_railgun-common.toml` | Strike range, cooldown, damage, crater size, block destruction and claim protection. |
| `config/orbital_railgun-client.toml` | Beam and targeting marker colors and opacity. |

### Energy, consumption and dimensions

These options are under `[orbitalStrike]` in the **server** config.

| Setting | Default | Behavior |
| :--- | :--- | :--- |
| `useEnergy` | `false` | Requires FE for shots outside Creative. The railgun can receive FE from a compatible charger. |
| `energyCost` | `100000000` | Sets both the FE cost of one shot and the railgun’s storage capacity when FE is enabled. |
| `consumeOnUse` | `false` | Consumes the railgun after an accepted shot outside Creative. |
| `blacklistedDimensions` | `[]` | Blocks the railgun from firing in listed dimensions. Use dimension IDs such as `minecraft:the_nether`. |

<details>
<summary><strong>Strike balance and terrain</strong></summary>

These options are under <code>[orbitalStrike]</code> in the <strong>common</strong> config.

| Setting | Default | Behavior |
| :--- | :--- | :--- |
| `range` | `256` | Maximum targeting range in blocks. |
| `cooldown` | `2400` | Cooldown in ticks. |
| `strikeDamage` | `80` | Base impact damage. |
| `destructionDiameter` | `16` | Strike diameter in blocks. |
| `suckEntities` | `true` | Pulls nearby entities toward the target before impact. |
| `maxBreakHardness` | `50` | Limits the hardness of solid blocks the strike can break. |
| `blacklistedBlocks` | Bedrock, end portal frames, end portals and barriers | Keeps listed blocks out of the strike’s destruction pass. |
| `minDestroyY` | `-64` | Lowest Y level affected, clamped to the world’s minimum build height. |
| `blocksPerTick` | `2000` | Limits the number of queued positions processed per tick. |
| `dropBlocks` | `false` | Drops loot from destroyed dry blocks when enabled. |

</details>

<details>
<summary><strong>Claim protection and operator command</strong></summary>

[FTB Chunks](https://www.curseforge.com/minecraft/mc-mods/ftb-chunks-forge) and [Open Parties and Claims](https://www.curseforge.com/minecraft/mc-mods/open-parties-and-claims) are optional integrations. The common config’s `[protection]` section has separate switches for FTB Chunks (`respectClaims`) and Open Parties and Claims (`respectOPACClaims`). Both are enabled by default when their integration is present. Entity damage, block breaking, explosions in claims, and operator bypass have their own settings.

Operators can schedule a strike at the terrain surface with `/orbitalstrike <x> <z> [power] [radius]`. The default power is `1`, and the default radius for this command is `3` blocks.

</details>

## Shader compatibility

With an **Iris or Oculus shaderpack active**, the mod disables its own targeting and strike post-processing to avoid conflicts. Turn the shaderpack off to see the railgun’s full visual effects.

When reporting a rendering issue, include your GPU, resolution, window mode, FOV, and shaderpack status. For crashes, include the relevant part of `latest.log`.

## Build from source

Use the Gradle wrapper with a **Java 21** JDK.

| Task | Windows | macOS / Linux |
| :--- | :--- | :--- |
| Build the JAR | `gradlew.bat build` | `./gradlew build` |
| Run the development client | `gradlew.bat runClient` | `./gradlew runClient` |
| Run the development server | `gradlew.bat runServer` | `./gradlew runServer` |

The JAR is written to `build/libs/`.

## Credits

- **Nxkoo** — NeoForge port and maintenance.
- **Mishkis** — original [Orbital Railgun](https://github.com/Mishkis/orbital-railgun). The port preserves the [original crafting recipe](https://github.com/Mishkis/orbital-railgun/blob/241a1c9ce5c902c5b0de190a06f22d9b5f851205/src/main/resources/data/orbital_railgun/recipes/orbital_railgun.json) and builds on the [original Brazilian Portuguese translation](https://github.com/Mishkis/orbital-railgun/blob/241a1c9ce5c902c5b0de190a06f22d9b5f851205/src/client/resources/assets/orbital_railgun/lang/pt_br.json).
- **KingIronMan2011 and upstream contributors** — the [original translation pack](https://github.com/Mishkis/orbital-railgun/pull/9), adapted here for NeoForge. See the [upstream MIT notice](src/main/resources/META-INF/LICENSE-MISHKIS).
- **TysonTheEmber** — Forge porting work on [Orbital Railgun Reforged](https://www.curseforge.com/minecraft/mc-mods/orbital-railgun-reforged).
- **hyisnoob** — sound effects from [Orbital Railgun Reforged](https://www.curseforge.com/minecraft/mc-mods/orbital-railgun-reforged).
- **wchen1990** — original contribution for [FE, single-use mode and blocked dimensions](https://github.com/Nxkoo/orbital-railgun-neoforge-1.21.1/pull/2).

## License

Released under the [MIT License](LICENSE).
