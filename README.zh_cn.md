# Miller's Planet

[![Download on Modrinth](https://img.shields.io/badge/Download_on-Modrinth-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/carpet-sky-additions-millers-planet) [![Join Discord](https://img.shields.io/badge/Join-Discord-5865F2?style=for-the-badge&logo=discord&logoColor=white)](https://discord.gg/EDyrpjbCv4) [![Star on GitHub](https://img.shields.io/badge/Star_on-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/aste2d/Minecraft-Miller-s-Planet) [![Support on Ko-fi](https://img.shields.io/badge/Support_on-Ko--fi-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white)](https://ko-fi.com/aste2d)

![Miller's Planet](https://cdn.modrinth.com/data/cached_images/60754cb0aebf10e8c556efc59d12403c8ed6257c_0.webp)

Miller's Planet 是 [Carpet Sky Additions](https://modrinth.com/mod/carpet-sky-additions) 的独立维护分支。它在空岛下方的空旷区域生成地层和浅层流体，同时保留从有限起始资源逐步发展的玩法。

Read in other languages: [English](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.md) · [繁體中文](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.zh_tw.md) · [日本語](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.ja_jp.md)

## 世界生成

![Spawn island](https://cdn.modrinth.com/data/cached_images/2a7d4c60a2fd9335cf520ea3d8ae59f4b4a7030f.jpeg)

| 维度 | Y=62 地层 | Y=63 地层 |
| --- | --- | --- |
| 主世界 | 石头 | 水 |
| 下界 | 根据生物群系选择黑石、玄武岩、灵魂沙、绯红菌岩或诡异菌岩等方块 | 熔岩 |
| 末地 | 末地石 | 水 |

主世界的石头与浅水在空岛下方提供落脚处。玩家可以到达石层，并从那里向外扩建。下界使用熔岩，仍然存在危险。

## 进度展示

![米勒星球进度展示](docs/images/advancements-zh-cn.png)

<details>
<summary>与旧进度、原版进度的关系</summary>

- **踏入浅海**　沿用 `skyblock:progression/go_down`，描述引用《星际穿越》。默认橡树与无树开局的触发条件相同。
- **造出船吧**　新增 `skyblock:progression/boat`，挂在「踏入浅海」下。合成船或竹筏即可解锁。
- **谁还需要求雨？**　原「无需求雨」，沿用 `skyblock:progression/water_bucket`，挂在「踏入浅海」下。获得一桶水即可。
- **它蔓延了**　`skyblock:progression/natural_ice` 现在直接挂在「踏入浅海」下。标题呼应原版幽匿进度 `minecraft:adventure/kill_mob_near_sculk_catalyst`，条件是 16 格内水面自然结冰。
- **人往低处走2.0**　沿用原「航空时代」的 `skyblock:progression/cobblestone`。破开海床后，顺着水流往下探索。
- **人往低处走1.0**　沿用原活板门进度 `skyblock:progression/trapdoor`，移到「熔岩之海」下。在下界的关闭状态上半部木质活板门正下方放置一个方块。
- **炙手可热 → 熔岩之海**　`skyblock:progression/lava_bucket` 接在「村庄英雄」后。工具匠、武器匠和盔甲匠的赠礼熔岩桶带有来源标记。玩家收到后才会永久解锁米勒星球世界的下界传送门。
- **aste**　`aste:loaded/millers_planet` 在 `aste:root` 下登记此模组。玩法进度仍在独立的 `skyblock:progression/root` 标签页。

</details>

## 设计初衷

我为一个生存多人服务器制作了这个分支，服务器里的玩家对技术玩法有不同的熟悉程度。底部地层降低了起步时的惩罚，同时保留从少量资源开始、逐步获取各种物品的目标。浅海的外观来自《星际穿越》中的米勒星。

<details>
<summary>安装与兼容性</summary>

在米勒星球世界启用内置的 `carpetskyadditions:skyblock` 数据包，即可使用进度树和下界解锁规则。

从 [Modrinth](https://modrinth.com/mod/carpet-sky-additions-millers-planet/versions) 下载匹配 Minecraft 版本的文件，并安装该版本所需依赖，包括 [Fabric Carpet](https://modrinth.com/mod/carpet)。

Minecraft 1.16–1.18.2 请选用 SkyBlock 世界类型，并将配套的 `-datapack.zip` 放进存档的 `datapacks` 目录。专用服务端使用 `level-type=skyblock`。ZIP 可从 Modrinth 对应版本的文件列表或 [GitHub Releases](https://github.com/aste2d/Minecraft-Miller-s-Planet/releases) 下载。
1.16–1.19.2 的赠礼熔岩桶来自武器匠。1.16–1.18.2 沿用旧版进度 ID 前缀 `skyblock:skyblock/`。

不要同时安装原版 Carpet Sky Additions。按原项目的设置说明操作，并使用本分支的文件替代原文件。米勒星球的问题和功能建议请提交到本项目的 [GitHub Issues](https://github.com/aste2d/Minecraft-Miller-s-Planet/issues)。

</details>

<details>
<summary>技术说明与来源</summary>

本项目基于 Carpet Sky Additions，仓库保留其源码与上游版权声明。地形生成改动在生成地形时生效；上表坐标描述本分支各维度的地层布局。

</details>

## License

**MIT License**

See [LICENSE](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/LICENSE) for the full terms and copyright notice.
