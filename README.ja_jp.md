# Miller's Planet

[![Download on Modrinth](https://img.shields.io/badge/Download_on-Modrinth-00AF5C?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/carpet-sky-additions-millers-planet) [![Join Discord](https://img.shields.io/badge/Join-Discord-5865F2?style=for-the-badge&logo=discord&logoColor=white)](https://discord.gg/EDyrpjbCv4) [![Star on GitHub](https://img.shields.io/badge/Star_on-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/aste2d/Minecraft-Miller-s-Planet) [![Support on Ko-fi](https://img.shields.io/badge/Support_on-Ko--fi-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white)](https://ko-fi.com/aste2d)

![Miller's Planet](https://cdn.modrinth.com/data/cached_images/60754cb0aebf10e8c556efc59d12403c8ed6257c_0.webp)

Miller's Planet は [Carpet Sky Additions](https://modrinth.com/mod/carpet-sky-additions) から派生し、独立して開発・保守されているフォークです。スカイブロックの島の下に地層と浅い液体の層を生成し、限られた初期資源から発展する遊び方を残しています。

Read in other languages: [English](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.md) · [简体中文](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.zh_cn.md) · [繁體中文](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/README.zh_tw.md)

## ワールド生成

![Spawn island](https://cdn.modrinth.com/data/cached_images/2a7d4c60a2fd9335cf520ea3d8ae59f4b4a7030f.jpeg)

| ディメンション | Y=62 の層 | Y=63 の層 |
| --- | --- | --- |
| オーバーワールド | 石 | 水 |
| ネザー | バイオームに応じたブラックストーン、玄武岩、ソウルサンド、真紅のナイリウム、歪んだナイリウムなど | 溶岩 |
| ジ・エンド | エンドストーン | 水 |

オーバーワールドでは、島の下に石と浅い水の地面があります。石の層に降り、そこから建築を広げられます。ネザーでは水の代わりに溶岩があり、危険は残ります。

## 進捗

![ミラーの惑星の進捗紹介](docs/images/advancements-ja.png)

<details>
<summary>既存の進捗・バニラの進捗との関係</summary>

- **浅瀬へ**　`skyblock:progression/go_down` を継続。説明は映画『インターステラー』からの引用。オーク開始と木なし開始で条件は共通です。
- **ボートを作ろう**　「浅瀬へ」の下に `skyblock:progression/boat` を追加。ボートか竹のいかだを作ると達成できます。
- **雨乞いなんて必要？**　「浅瀬へ」の下の `skyblock:progression/water_bucket` を継続。水入りバケツを手に入れると達成できます。
- **広がる氷**　`skyblock:progression/natural_ice` を「浅瀬へ」の直下に移動。バニラのスカルク進捗 `minecraft:adventure/kill_mob_near_sculk_catalyst` が元ネタです。16 ブロック以内で水面が自然凍結すると達成できます。
- **低いほうへ 2.0**　旧石材進捗の `skyblock:progression/cobblestone` を継続。海底を掘り抜いて、水の流れに沿って下へ進みます。
- **低いほうへ 1.0**　旧トラップドア進捗 `skyblock:progression/trapdoor` を「溶岩の海」の下に移動。ネザーで閉じた上付きの木製トラップドアの真下にブロックを置きます。
- **アツアツ → 溶岩の海**　`skyblock:progression/lava_bucket` は村の英雄進捗の先にあります。道具鍛冶・武器鍛冶・防具鍛冶からの贈り物の溶岩入りバケツを受け取ると、そのプレイヤーのミラーの惑星でのネザーポータルが解放されます。
- **aste**　`aste:loaded/millers_planet` を `aste:root` の下に登録。プレイ用の進捗ツリーは独立した `skyblock:progression/root` にあります。

</details>

## 制作のきっかけ

テクニカルな Minecraft への慣れが異なるプレイヤーが集まる、サバイバルのマルチプレイサーバー向けに作りました。下部の地層によって序盤の厳しさを抑えつつ、少ない資源からさまざまなアイテムを集める目標を残しています。浅い海の景観は、映画『インターステラー』のミラーの惑星に着想を得ています。

<details>
<summary>導入と互換性</summary>

ミラーの惑星で進捗ツリーとネザーの解放条件を有効にするには、同梱の `carpetskyadditions:skyblock` データパックを有効にしてください。

[Modrinth](https://modrinth.com/mod/carpet-sky-additions-millers-planet/versions) から Minecraft のバージョンに合うファイルを選び、[Fabric Carpet](https://modrinth.com/mod/carpet) など、そのリリースで必要な依存 MOD を導入してください。

Minecraft 1.16–1.18.2 ではワールドタイプに SkyBlock を選び、対応する `-datapack.zip` をワールドの `datapacks` フォルダーに入れてください。専用サーバーの設定は `level-type=skyblock` です。ZIP は Modrinth の各バージョンのファイル一覧と [GitHub Releases](https://github.com/aste2d/Minecraft-Miller-s-Planet/releases) から入手できます。
1.16–1.19.2 では、武器鍛冶の村人が溶岩入りバケツを贈ります。1.16–1.18.2 の進捗 ID は従来の `skyblock:skyblock/` で始まります。

元の Carpet Sky Additions と同時には導入しないでください。元プロジェクトの設定手順に従い、ファイルをこのフォークのものに置き換えます。ミラーの惑星の不具合や機能提案は、[GitHub Issues](https://github.com/aste2d/Minecraft-Miller-s-Planet/issues) にお寄せください。

</details>

<details>
<summary>技術情報と出典</summary>

本プロジェクトは Carpet Sky Additions を基にしています。リポジトリにはソースと上流の著作権表示を保持しています。地形の変更は地形生成時に適用されます。上の座標は、このフォークの各ディメンションの地層配置を示しています。

</details>

## License

**MIT License**

See [LICENSE](https://github.com/aste2d/Minecraft-Miller-s-Planet/blob/main/LICENSE) for the full terms and copyright notice.
