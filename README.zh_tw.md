# Miller's Planet

[![Download on Modrinth](https://img.shields.io/badge/Download_on-Modrinth-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/carpet-sky-additions-millers-planet) [![Join Discord](https://img.shields.io/badge/Join-Discord-5865F2?style=for-the-badge&logo=discord&logoColor=white)](https://discord.gg/EDyrpjbCv4) [![Star on GitHub](https://img.shields.io/badge/Star_on-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/aste2d/Minecraft-Miller-s-Planet) [![Support on Ko-fi](https://img.shields.io/badge/Support_on-Ko--fi-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white)](https://ko-fi.com/aste2d)

![Miller's Planet](https://cdn.modrinth.com/data/cached_images/60754cb0aebf10e8c556efc59d12403c8ed6257c_0.webp)

Miller's Planet 是 [Carpet Sky Additions](https://modrinth.com/mod/carpet-sky-additions) 的獨立維護分支。它在空島下方的空曠區域生成地層和淺層流體，同時保留從有限起始資源逐步發展的玩法。

Read in other languages: [English](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.md) · [简体中文](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.zh_cn.md) · [日本語](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.ja_jp.md)

## 世界生成

![Spawn island](https://cdn.modrinth.com/data/cached_images/2a7d4c60a2fd9335cf520ea3d8ae59f4b4a7030f.jpeg)

| 維度 | Y=62 地層 | Y=63 地層 |
| --- | --- | --- |
| 主世界 | 石頭 | 水 |
| 地獄 | 依生態域選擇黑石、玄武岩、靈魂砂、緋紅菌岩或扭曲菌岩等方塊 | 熔岩 |
| 終界 | 終界石 | 水 |

主世界的石頭與淺水在空島下方提供落腳處。玩家可以到達石層，並從那裡向外擴建。地獄使用熔岩，仍然存在危險。

## 進度展示

![米勒星球進度展示](docs/images/advancements-zh-tw.png)

<details>
<summary>與舊進度、原版進度的關係</summary>

- **踏入淺海**　沿用 `skyblock:progression/go_down`，描述引用《星際效應》。預設橡樹與無樹開局的觸發條件相同。
- **造艘船吧**　新增 `skyblock:progression/boat`，掛在「踏入淺海」下。合成船或竹筏即可解鎖。
- **誰還需要求雨？**　原「無需求雨」，沿用 `skyblock:progression/water_bucket`，掛在「踏入淺海」下。取得一桶水即可。
- **它蔓延了**　`skyblock:progression/natural_ice` 現在直接掛在「踏入淺海」下。標題呼應原版伏聆進度 `minecraft:adventure/kill_mob_near_sculk_catalyst`，條件是 16 格內水面自然結冰。
- **人往低處走2.0**　沿用原取石進度的 `skyblock:progression/cobblestone`。破開海床後，順著水流往下探索。
- **人往低處走1.0**　沿用原地板門進度 `skyblock:progression/trapdoor`，移到「熔岩之海」下。在地獄的關閉狀態上半部木質地板門正下方放置一個方塊。
- **炙手可熱 → 熔岩之海**　`skyblock:progression/lava_bucket` 接在村莊英雄進度後。工具匠、武器匠和盔甲匠的贈禮熔岩桶帶有來源標記。玩家收到後才會永久解鎖米勒星球世界的地獄傳送門。
- **aste**　`aste:loaded/millers_planet` 在 `aste:root` 下登記此模組。玩法進度仍在獨立的 `skyblock:progression/root` 分頁。

</details>

## 設計初衷

我為一個生存多人伺服器製作了這個分支，伺服器裡的玩家對技術玩法有不同的熟悉程度。底部地層降低了起步時的懲罰，同時保留從少量資源開始、逐步取得各種物品的目標。淺海的外觀來自《星際效應》中的米勒星。

<details>
<summary>安裝與相容性</summary>

在米勒星球世界啟用內建的 `carpetskyadditions:skyblock` 資料包，即可使用進度樹與地獄解鎖規則。

從 [Modrinth](https://modrinth.com/mod/carpet-sky-additions-millers-planet/versions) 下載相符的 Minecraft 版本檔案，並安裝該版本所需相依套件，包括 [Fabric Carpet](https://modrinth.com/mod/carpet)。

Minecraft 1.16–1.18.2 請選用 SkyBlock 世界類型，並將隨附的 `-datapack.zip` 放入存檔的 `datapacks` 資料夾。專用伺服器使用 `level-type=skyblock`。ZIP 可從 Modrinth 對應版本的檔案清單或 [GitHub Releases](https://github.com/aste2d/Minecraft-Miller-s-Planet/releases) 下載。
1.16–1.19.2 的贈禮熔岩桶來自武器匠。1.16–1.18.2 沿用舊版進度 ID 前綴 `skyblock:skyblock/`。

不要同時安裝原版 Carpet Sky Additions。按原專案的設定說明操作，並使用本分支的檔案替代原檔案。米勒星球的問題與功能建議請提交至本專案的 [GitHub Issues](https://github.com/aste2d/Minecraft-Miller-s-Planet/issues)。

</details>

<details>
<summary>技術說明與來源</summary>

本專案基於 Carpet Sky Additions，儲存庫保留其原始碼與上游版權聲明。地形生成改動於生成地形時生效；上表座標描述本分支各維度的地層配置。

</details>

## License

**MIT License**

See [LICENSE](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/LICENSE) for the full terms and copyright notice.
