# litematica-hud-zh

把投影（Litematica）右上角 **Block Info Lines** 里的方块注册名（如 `minecraft:kelp`）换成游戏当前语言的方块名（简体中文下为「海带」）。同时把写死的 `Schematic:` / `Client:` 显示为「原理图:」/「客户端:」。

协议：**MIT**

## 支持情况

本模组针对 **masa 原版投影 0.17.4** 的 `OverlayRenderer.addBlockInfoLines` 做 Mixin，版本不对就不会生效，也可能直接打不进游戏。

### 已适配（按此组合编译）

| 项目 | 版本 |
| --- | --- |
| Minecraft | **1.20.4** |
| 加载器 | Fabric Loader **0.16.14** |
| Fabric API | **0.97.2+1.20.4** |
| 投影 Litematica | **0.17.4**（`fi.dy.masa`，例如 `litematica-fabric-1.20.4-0.17.4`） |
| MaLiLib | **0.18.4-alpha.1** |
| Java | 17+ |
| 端 | 仅客户端 |

游戏语言为简体中文时，方块名走原版译名。切到其他语言时，方块名会跟着游戏语言变；标题「原理图:」「客户端:」目前仍是中文。

### 明确不支持

- Forge / NeoForge / Quilt（未测试）
- Minecraft 1.20.1、1.21 及更新版本
- [Sakura Ryoko](https://github.com/sakura-ryoko/litematica) 重写后的投影（包名和 HUD 实现都不同）
- 把模组装到服务端
- 方块状态属性行：`age: 3`、`facing: north` 等仍是内部名，不会译成「年龄」「朝向」

### 安装

1. 确认 `mods` 里已有对应版本的投影和 MaLiLib。
2. 把 [Releases](https://github.com/GoldenEagle1527/litematica-hud-zh/releases) 里的 `litematica-hud-zh-1.0.0.jar` 放进同一 `mods` 目录。
3. **完全退出**后再启动游戏（不要只退回标题画面）。

对准投影幽灵方块时，右上角应变为「原理图:」+ 中文方块名。若仍是 `minecraft:kelp`，查看 `logs/latest.log` 中的 `litematica-hud-zh` / mixin 报错。
