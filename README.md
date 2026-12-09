# Miller's Planet

[![Download on Modrinth](https://img.shields.io/badge/Download_on-Modrinth-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/carpet-sky-additions-millers-planet) [![Join Discord](https://img.shields.io/badge/Join-Discord-5865F2?style=for-the-badge&logo=discord&logoColor=white)](https://discord.gg/EDyrpjbCv4) [![Star on GitHub](https://img.shields.io/badge/Star_on-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/aste2d/Minecraft-Miller-s-Planet) [![Support on Ko-fi](https://img.shields.io/badge/Support_on-Ko--fi-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white)](https://ko-fi.com/aste2d)

![Miller's Planet](https://cdn.modrinth.com/data/cached_images/60754cb0aebf10e8c556efc59d12403c8ed6257c_0.webp)

Miller's Planet is an independently maintained fork of [Carpet Sky Additions](https://modrinth.com/mod/carpet-sky-additions). It replaces the empty space beneath skyblock islands with terrain and shallow fluid layers, while retaining progression from limited starting resources.

Read in other languages: [简体中文](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.zh_cn.md) · [繁體中文](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.zh_tw.md) · [日本語](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.ja_jp.md)

## World generation

![Spawn island](https://cdn.modrinth.com/data/cached_images/2a7d4c60a2fd9335cf520ea3d8ae59f4b4a7030f.jpeg)

| Dimension | Layer at Y=62 | Layer at Y=63 |
| --- | --- | --- |
| Overworld | Stone | Water |
| Nether | Blocks chosen by biome, including Blackstone, Basalt, Soul Sand, Crimson Nylium or Warped Nylium | Lava |
| End | End Stone | Water |

The Overworld's stone and shallow water provide a surface below the islands. Players can reach the stone layer and build outward from it. The Nether uses lava instead of water and remains hazardous.

## Advancements

![Selected Miller’s Planet advancements](docs/images/advancements-en.png)

<details>
<summary>Advancement relationships and maintenance</summary>

- **Into the Shallows**　Keeps `skyblock:progression/go_down`. The description quotes *Interstellar*. Both default Oak and No Tree use the same shallow-ocean trigger.
- **Let’s Build a Boat**　New `skyblock:progression/boat`, under Into the Shallows. Craft a boat or bamboo raft.
- **Who Needs to Pray for Rain?**　Keeps `skyblock:progression/water_bucket` under Into the Shallows. It still triggers when you obtain a water bucket.
- **It Spreads**　`skyblock:progression/natural_ice` is now directly under Into the Shallows. It riffs on the vanilla sculk advancement `minecraft:adventure/kill_mob_near_sculk_catalyst`. Water must freeze naturally within 16 blocks.
- **Going Down 2.0**　Keeps `skyblock:progression/cobblestone`, which previously displayed **Space Age**. Break the seabed, then follow the flowing water down.
- **Going Down 1.0**　Repurposes `skyblock:progression/trapdoor` (formerly **Crawling Down**) under **A Sea of Lava**. In the Nether, place a block directly beneath a closed, top-half wooden trapdoor.
- **Hot to Handle → A Sea of Lava**　`skyblock:progression/lava_bucket` follows **Big Hero 6**. The toolsmith, weaponsmith and armorer gift tables mark their lava buckets. Receiving a marked bucket permanently unlocks Nether portals for that player in a Miller’s Planet world.
- **aste**　`aste:loaded/millers_planet` is a catalog entry under `aste:root`. The gameplay tree starts at `skyblock:progression/root`.

</details>

## Design intent

I made this fork for a survival multiplayer server where players had different levels of experience with technical Minecraft. The lower terrain layers make the starting conditions less punishing while keeping the goal of obtaining resources from a small beginning. The shallow ocean is inspired by Miller's Planet in *Interstellar*.

<details>
<summary>Installation and compatibility</summary>

Enable the built-in `carpetskyadditions:skyblock` data pack in Miller’s Planet worlds to use the progression tree and the Nether unlock.

Download the release for your Minecraft version from [Modrinth](https://modrinth.com/mod/carpet-sky-additions-millers-planet/versions). Install its required dependencies, including [Fabric Carpet](https://modrinth.com/mod/carpet).

For Minecraft 1.16–1.18.2, select the SkyBlock world type and put the matching `-datapack.zip` in the world’s `datapacks` folder. Dedicated servers use `level-type=skyblock`. The ZIP is listed under the Modrinth version’s files and attached to the [GitHub release](https://github.com/aste2d/Minecraft-Miller-s-Planet/releases).
In the 1.16–1.19.2 builds, the weaponsmith gives the lava bucket. The 1.16–1.18.2 builds retain the older `skyblock:skyblock/` advancement IDs.

Do not install the original Carpet Sky Additions alongside this fork. Follow the original project's setup instructions, using this fork's file in its place. Report Miller’s Planet bugs and feature requests on [GitHub Issues](https://github.com/aste2d/Minecraft-Miller-s-Planet/issues).

</details>

<details>
<summary>Technical details and attribution</summary>

This project derives from Carpet Sky Additions. Its source and upstream copyright notice are retained in the repository. The generation changes apply when terrain is generated; the layer coordinates above describe this fork's dimension layout.

</details>

## License

**MIT License**

See [LICENSE](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/LICENSE) for the full terms and copyright notice.
