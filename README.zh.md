<p align="center">
  <a href="./README.md"><img src="./screenshots/flags/gb.svg" width="18" height="12" alt="EN"> English</a> ·
  <a href="./README.fr.md"><img src="./screenshots/flags/fr.svg" width="18" height="12" alt="FR"> Français</a> ·
  <a href="./README.es.md"><img src="./screenshots/flags/es.svg" width="18" height="12" alt="ES"> Español</a> ·
  <a href="./README.it.md"><img src="./screenshots/flags/it.svg" width="18" height="12" alt="IT"> Italiano</a> ·
  <a href="./README.de.md"><img src="./screenshots/flags/de.svg" width="18" height="12" alt="DE"> Deutsch</a> ·
  <a href="./README.pt.md"><img src="./screenshots/flags/pt.svg" width="18" height="12" alt="PT"> Português</a> ·
  <a href="./README.nl.md"><img src="./screenshots/flags/nl.svg" width="18" height="12" alt="NL"> Nederlands</a> ·
  <a href="./README.ru.md"><img src="./screenshots/flags/ru.svg" width="18" height="12" alt="RU"> Русский</a> ·
  <strong><img src="./screenshots/flags/cn.svg" width="18" height="12" alt="ZH"> 中文</strong> ·
  <a href="./README.ja.md"><img src="./screenshots/flags/jp.svg" width="18" height="12" alt="JA"> 日本語</a>
</p>

<p align="center">
  <img src="./screenshots/logo.svg" alt="Dice10K 图标" width="88" height="88">
</p>

<h1 align="center">Dice10K</h1>

<p align="center">
  <strong>免费、轻量、100% 离线的一万点骰子游戏（Farkle / Zilch）Android 记分应用。</strong>
</p>

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/github/v/release/furcy75/Dice10k?color=167D68&label=APK&style=flat-square" alt="最新版本">
  </a>
  <a href="https://github.com/furcy75/Dice10k/releases">
    <img src="https://img.shields.io/github/downloads/furcy75/Dice10k/total?color=167D68&label=%E4%B8%8B%E8%BD%BD%E9%87%8F&style=flat-square" alt="总下载量">
  </a>
  <a href="https://github.com/furcy75/Dice10k/actions/workflows/build-release.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/furcy75/Dice10k/build-release.yml?style=flat-square&label=Build" alt="构建状态">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/%E8%AE%B8%E5%8F%AF%E8%AF%81-GPL--3.0-blue?style=flat-square" alt="GPL-3.0 许可证">
  </a>
  <img src="https://img.shields.io/badge/Android-6.0%2B%20(API%2023)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 6.0+">
  <img src="https://img.shields.io/badge/%E8%AF%AD%E8%A8%80-10-informational?style=flat-square" alt="10 种语言: FR, EN, ES, IT, DE, PT, NL, RU, ZH, JA">
</p>

<p align="center">
  <a href="https://github.com/sponsors/furcy75">
    <img src="https://img.shields.io/badge/GitHub%20Sponsors-%E6%94%AF%E6%8C%81-EA4AAA?style=flat-square&logo=githubsponsors&logoColor=white" alt="GitHub Sponsors">
  </a>
</p>

<p align="center">
  <a href="#-下载与安装-apk">下载 APK</a> ·
  <a href="#-界面预览">预览</a> ·
  <a href="#-功能特色">功能</a> ·
  <a href="#-支持的规则">规则</a> ·
  <a href="#-从源码构建">构建</a> ·
  <a href="#-参与贡献">贡献</a> ·
  <a href="#-支持项目">支持</a>
</p>

---

**Dice10K** 是一款专为线下实体骰子游戏（*一万点* / *Farkle* / *Zilch*）打造的记分助手。玩家投掷实体骰子并输入回合得分，应用自动处理总分计算、600 分开局门槛、得分阶段、三次失败扣分、同分连锁抵消，以及**恰好 10,000 分获胜**规则。

- **极致轻量**：约 50 KB，采用纯原生 Android Java 编写，零外部依赖。
- **隐私优先**：**零 Android 权限**，无广告，无追踪，100% 离线运行。
- **自由开源**：遵循 GNU GPL v3 开源协议。

---

## 📥 下载与安装 APK

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/badge/%E4%B8%8B%E8%BD%BD%E6%9C%80%E6%96%B0%20APK-GitHub%20Releases-167D68?style=for-the-badge&logo=android&logoColor=white" alt="在 GitHub Releases 下载 APK">
  </a>
</p>

### 在 Android 上直接安装
1. 打开 **[Releases](https://github.com/furcy75/Dice10k/releases/latest)** 页面并下载 `Dice10K-v*.apk`。
2. 在手机上点击下载好的 APK 文件。
3. 如系统提示，请允许从此来源安装应用（*“安装未知应用”*）。
4. *(可选)* 使用每个版本附带的 `.sha256` 校验文件验证完整性。

### 通过 ADB 安装（电脑）
```sh
adb install -r Dice10K-v1.2.0.apk
```

---

## 📱 界面预览

<p align="center">
  <img src="./screenshots/accueil.svg" alt="Dice10K 主界面" width="235">
  <img src="./screenshots/partie.svg" alt="记分板与回合录入界面" width="235">
  <img src="./screenshots/abandon.svg" alt="历史记录与删除确认" width="235">
</p>

---

## ✨ 功能特色

| 功能 | 说明 |
|---|---|
| **2 至 8 名玩家** | 快速选择人数并自定义玩家名称。 |
| **完整回合记录** | 输入得分、记录失败，或输入负数进行手动修正。 |
| **阶段与三次失败规则** | 自动记录每个阶段的失败标记，满三次自动扣除该阶段得分。 |
| **同分连锁抵消** | 追平对手总分时自动扣除其最近一次得分，并弹窗展示连锁抵消详情。 |
| **恰好 10,000 分获胜** | 超出 10,000 分会取消本回合得分并记为失败；获胜后自动锁定游戏并显示胜者。 |
| **历史记录与断点续玩** | 一键继续未完成的对局、查看每位玩家阶段详情、撤销录入与管理历史对局。 |
| **内置 10 种语言** | 自动匹配系统语言并支持随时切换：**Français, English, Español, Italiano, Deutsch, Português, Nederlands, Русский, 中文, 日本語**。 |
| **100% 离线** | 本地 SQLite 数据库，无需网络连接。 |

---

## 📜 支持的规则

- **600 分开局**：单回合至少获得 **600 分**方可开局（总分降至 0 或以下时需重新开局）。
- **恰好 10,000 分获胜**：超出 10,000 分的得分将被拒绝并记为一次失败。
- **三次失败规则**：失败标记归属当前阶段；累计 3 次失败后，该阶段得分将被扣除。
- **持平与连锁抵消**：总分恰好追平对手时，对手失去最近一次成功得分，若产生新持平则连锁触发。

👉 在 **[REGLES.md](./REGLES.md)** 中查看全部 10 种语言的完整规则。

---

## 🛠️ 从源码构建

### 环境要求
- **JDK 17**（或 21）
- **Android SDK**（含 **Android SDK Platform 35**）

### 构建命令
```sh
git clone https://github.com/furcy75/Dice10k.git
cd Dice10k
./gradlew assembleDebug
```

Windows 系统：
```powershell
.\gradlew.bat assembleDebug
```

生成的 APK 位于：
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔒 隐私说明

Dice10K **不请求任何 Android 权限**（甚至不需要网络权限）。
玩家姓名、分数和对局历史仅保存在本地私有 SQLite 数据库中。

---

## 💖 支持项目

Dice10K 将始终保持**免费、开源且无广告**。
- ⭐ 在 GitHub 上为本项目点亮 **Star**；
- 💖 通过 **[GitHub Sponsors](https://github.com/sponsors/furcy75)** 赞助开发；
- 🐛 反馈问题、提出建议或协助翻译！

---

## 🤝 参与贡献

欢迎各种形式的贡献！请参阅 **[CONTRIBUTING.md](./CONTRIBUTING.md)**，或提交 [Issue](https://github.com/furcy75/Dice10k/issues) / [Pull Request](https://github.com/furcy75/Dice10k/pulls)。

---

## 📄 许可证

本项目基于 **[GNU General Public License v3.0 (GPL-3.0)](./LICENSE)** 协议分发。
