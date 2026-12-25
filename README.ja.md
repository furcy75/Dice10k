<p align="center">
  <a href="./README.md"><img src="./screenshots/flags/gb.svg" width="18" height="12" alt="EN"> English</a> ·
  <a href="./README.fr.md"><img src="./screenshots/flags/fr.svg" width="18" height="12" alt="FR"> Français</a> ·
  <a href="./README.es.md"><img src="./screenshots/flags/es.svg" width="18" height="12" alt="ES"> Español</a> ·
  <a href="./README.it.md"><img src="./screenshots/flags/it.svg" width="18" height="12" alt="IT"> Italiano</a> ·
  <a href="./README.de.md"><img src="./screenshots/flags/de.svg" width="18" height="12" alt="DE"> Deutsch</a> ·
  <a href="./README.pt.md"><img src="./screenshots/flags/pt.svg" width="18" height="12" alt="PT"> Português</a> ·
  <a href="./README.nl.md"><img src="./screenshots/flags/nl.svg" width="18" height="12" alt="NL"> Nederlands</a> ·
  <a href="./README.ru.md"><img src="./screenshots/flags/ru.svg" width="18" height="12" alt="RU"> Русский</a> ·
  <a href="./README.zh.md"><img src="./screenshots/flags/cn.svg" width="18" height="12" alt="ZH"> 中文</a> ·
  <strong><img src="./screenshots/flags/jp.svg" width="18" height="12" alt="JA"> 日本語</strong>
</p>

<p align="center">
  <img src="./screenshots/logo.svg" alt="Dice10K ロゴ" width="88" height="88">
</p>

<h1 align="center">Dice10K</h1>

<p align="center">
  <strong>無料・軽量・完全オフラインで使える10,000ダイスゲーム（Farkle / Zilch）用 Android スコア記録アプリ。</strong>
</p>

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/github/v/release/furcy75/Dice10k?color=167D68&label=APK&style=flat-square" alt="最新リリース">
  </a>
  <a href="https://github.com/furcy75/Dice10k/releases">
    <img src="https://img.shields.io/github/downloads/furcy75/Dice10k/total?color=167D68&label=%E3%83%80%E3%82%A6%E3%83%B3%E3%83%AD%E3%83%BC%E3%83%89&style=flat-square" alt="総ダウンロード数">
  </a>
  <a href="https://github.com/furcy75/Dice10k/actions/workflows/build-release.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/furcy75/Dice10k/build-release.yml?style=flat-square&label=Build" alt="ビルド状況">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/%E3%83%A9%E3%82%A4%E3%82%BB%E3%83%B3%E3%82%B9-GPL--3.0-blue?style=flat-square" alt="GPL-3.0 ライセンス">
  </a>
  <img src="https://img.shields.io/badge/Android-6.0%2B%20(API%2023)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 6.0+">
  <img src="https://img.shields.io/badge/%E8%A8%80%E8%AA%9E-10-informational?style=flat-square" alt="10言語対応: FR, EN, ES, IT, DE, PT, NL, RU, ZH, JA">
</p>

<p align="center">
  <a href="https://github.com/sponsors/furcy75">
    <img src="https://img.shields.io/badge/GitHub%20Sponsors-%E6%94%AF%E6%8F%B4-EA4AAA?style=flat-square&logo=githubsponsors&logoColor=white" alt="GitHub Sponsors">
  </a>
</p>

<p align="center">
  <a href="#-apk-のダウンロードとインストール">APK ダウンロード</a> ·
  <a href="#-プレビュー">プレビュー</a> ·
  <a href="#-機能">機能</a> ·
  <a href="#-対応ルール">ルール</a> ·
  <a href="#-ソースからビルド">ビルド</a> ·
  <a href="#-コントリビュート">コントリビュート</a> ·
  <a href="#-プロジェクトを支援">支援</a>
</p>

---

**Dice10K** は、実際のサイコロを使って遊ぶテーブルゲーム（*10,000* / *Farkle* / *Zilch*）のためのスコア記録アプリです。各ターンの点数を入力するだけで、合計計算、600点の開始条件、スコア段階、3回失敗ペナルティ、同点時の連鎖奪取、そして**ちょうど10,000点での勝利**を自動管理します。

- **超軽量**：約 50 KB。外部ライブラリ不使用の純粋な Android Java 製。
- **プライバシー重視**：**Android 権限ゼロ**、広告なし、トラッキングなし、完全オフライン。
- **オープンソース**：GNU GPL v3 ライセンスで公開。

---

## 📥 APK のダウンロードとインストール

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/badge/%E6%9C%80%E6%96%B0%20APK%20%E3%82%92%E3%83%80%E3%82%A6%E3%83%B3%E3%83%AD%E3%83%BC%E3%83%89-GitHub%20Releases-167D68?style=for-the-badge&logo=android&logoColor=white" alt="GitHub Releases で APK をダウンロード">
  </a>
</p>

### Android 端末に直接インストール
1. **[Releases](https://github.com/furcy75/Dice10k/releases/latest)** ページから `Dice10K-v*.apk` をダウンロードします。
2. ダウンロードした APK ファイルをタップします。
3. 必要に応じて、この提供元からのインストール（*「不明なアプリのインストール」*）を許可します。
4. *(任意)* 各リリースに添付された `.sha256` チェックサムでファイルの整合性を検証できます。

### ADB でインストール（PC）
```sh
adb install -r Dice10K-v1.2.0.apk
```

---

## 📱 プレビュー

<p align="center">
  <img src="./screenshots/accueil.svg" alt="Dice10K ホーム画面" width="235">
  <img src="./screenshots/partie.svg" alt="スコアボードとターン入力画面" width="235">
  <img src="./screenshots/abandon.svg" alt="ゲーム履歴と削除確認画面" width="235">
</p>

---

## ✨ 機能

| 機能 | 詳細 |
|---|---|
| **2〜8人プレイ対応** | プレイヤー人数を素早く選び、自由に名前を設定可能。 |
| **充実したターン管理** | 得点入力、失敗の記録、マイナス入力による手動修正に対応。 |
| **段階と3回失敗ルール** | 各段階の失敗マークを自動記録し、3回目の失敗でその段階の点数を自動取消。 |
| **同点による連鎖奪取** | 相手とちょうど同点になると相手の直近獲得点を取り消し、新たな同点も連鎖処理して一覧表示。 |
| **ちょうど10,000点で勝利** | 10,000点超過は失敗扱い。ちょうど到達するとゲーム終了となり勝者を表示。 |
| **履歴と再開機能** | 進行中ゲームの即時再開、プレイヤー別の段階詳細、入力の取り消し、履歴管理。 |
| **10言語内蔵** | 端末の言語を自動検出し、いつでも切り替え可能：**Français, English, Español, Italiano, Deutsch, Português, Nederlands, Русский, 中文, 日本語**。 |
| **100% オフライン** | ローカル SQLite データベースを使用。インターネット接続不要。 |

---

## 📜 対応ルール

- **600点の開始条件**：1ターンで **600点以上** 獲得して開始（合計が0点以下になった場合も再開に600点必要）。
- **ちょうど10,000点で勝利**：10,000点を超過したスコアは無効となり失敗扱い。
- **3回失敗ルール**：失敗マークは現在の段階に紐づき、3回目の失敗でその段階の獲得点が取り消されます。
- **同点と連鎖奪取**：相手とちょうど同点になると相手の直近の獲得点が取り消され、新たな同点が発生すれば連鎖します。

👉 全10言語の詳しいルールは **[REGLES.md](./REGLES.md)** をご覧ください。

---

## 🛠️ ソースからビルド

### 必要環境
- **JDK 17**（または 21）
- **Android SDK**（**Android SDK Platform 35**）

### コマンド
```sh
git clone https://github.com/furcy75/Dice10k.git
cd Dice10k
./gradlew assembleDebug
```

Windows の場合：
```powershell
.\gradlew.bat assembleDebug
```

生成される APK のパス：
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔒 プライバシー

Dice10K は **Android 権限を一切要求しません**（ネットワーク権限もなし）。
プレイヤー名、スコア、履歴はすべて端末内のプライベートな SQLite データベースにのみ保存されます。

---

## 💖 プロジェクトを支援

Dice10K は今後も**無料・オープンソース・広告なし**であり続けます。
- ⭐ GitHub リポジトリに **Star** を付ける；
- 💖 **[GitHub Sponsors](https://github.com/sponsors/furcy75)** で開発を支援する；
- 🐛 バグ報告、改善提案、翻訳協力も大歓迎です！

---

## 🤝 コントリビュート

バグ修正・テスト追加・翻訳などの貢献を歓迎します。**[CONTRIBUTING.md](./CONTRIBUTING.md)** をご覧いただくか、[Issue](https://github.com/furcy75/Dice10k/issues) / [Pull Request](https://github.com/furcy75/Dice10k/pulls) を作成してください。

---

## 📄 ライセンス

**[GNU General Public License v3.0 (GPL-3.0)](./LICENSE)** のもとで配布されています。
