<p align="center">
  <a href="./README.md"><img src="./screenshots/flags/gb.svg" width="18" height="12" alt="EN"> English</a> ·
  <a href="./README.fr.md"><img src="./screenshots/flags/fr.svg" width="18" height="12" alt="FR"> Français</a> ·
  <a href="./README.es.md"><img src="./screenshots/flags/es.svg" width="18" height="12" alt="ES"> Español</a> ·
  <a href="./README.it.md"><img src="./screenshots/flags/it.svg" width="18" height="12" alt="IT"> Italiano</a> ·
  <a href="./README.de.md"><img src="./screenshots/flags/de.svg" width="18" height="12" alt="DE"> Deutsch</a> ·
  <a href="./README.pt.md"><img src="./screenshots/flags/pt.svg" width="18" height="12" alt="PT"> Português</a> ·
  <a href="./README.nl.md"><img src="./screenshots/flags/nl.svg" width="18" height="12" alt="NL"> Nederlands</a> ·
  <strong><img src="./screenshots/flags/ru.svg" width="18" height="12" alt="RU"> Русский</strong> ·
  <a href="./README.zh.md"><img src="./screenshots/flags/cn.svg" width="18" height="12" alt="ZH"> 中文</a> ·
  <a href="./README.ja.md"><img src="./screenshots/flags/jp.svg" width="18" height="12" alt="JA"> 日本語</a>
</p>

<p align="center">
  <img src="./screenshots/logo.svg" alt="Логотип Dice10K" width="88" height="88">
</p>

<h1 align="center">Dice10K</h1>

<p align="center">
  <strong>Бесплатное, лёгкое и полностью автономное Android-приложение для подсчёта очков в игре «10 000» (Farkle / Zilch).</strong>
</p>

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/github/v/release/furcy75/Dice10k?color=167D68&label=APK&style=flat-square" alt="Последний релиз">
  </a>
  <a href="https://github.com/furcy75/Dice10k/releases">
    <img src="https://img.shields.io/github/downloads/furcy75/Dice10k/total?color=167D68&label=%D0%A1%D0%BA%D0%B0%D1%87%D0%B8%D0%B2%D0%B0%D0%BD%D0%B8%D1%8F&style=flat-square" alt="Всего скачиваний">
  </a>
  <a href="https://github.com/furcy75/Dice10k/actions/workflows/build-release.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/furcy75/Dice10k/build-release.yml?style=flat-square&label=Build" alt="Статус сборки">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/%D0%9B%D0%B8%D1%86%D0%B5%D0%BD%D0%B7%D0%B8%D1%8F-GPL--3.0-blue?style=flat-square" alt="Лицензия GPL-3.0">
  </a>
  <img src="https://img.shields.io/badge/Android-6.0%2B%20(API%2023)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 6.0+">
  <img src="https://img.shields.io/badge/%D0%AF%D0%B7%D1%8B%D0%BA%D0%B8-10-informational?style=flat-square" alt="10 языков: FR, EN, ES, IT, DE, PT, NL, RU, ZH, JA">
</p>

<p align="center">
  <a href="https://github.com/sponsors/furcy75">
    <img src="https://img.shields.io/badge/GitHub%20Sponsors-%D0%9F%D0%BE%D0%B4%D0%B4%D0%B5%D1%80%D0%B6%D0%B0%D1%82%D1%8C-EA4AAA?style=flat-square&logo=githubsponsors&logoColor=white" alt="GitHub Sponsors">
  </a>
</p>

<p align="center">
  <a href="#-скачать-и-установить-apk">Скачать APK</a> ·
  <a href="#-предпросмотр">Предпросмотр</a> ·
  <a href="#-возможности">Возможности</a> ·
  <a href="#-поддерживаемые-правила">Правила</a> ·
  <a href="#-сборка-из-исходников">Сборка</a> ·
  <a href="#-участие-в-разработке">Участие</a> ·
  <a href="#-поддержать-проект">Поддержать</a>
</p>

---

**Dice10K** — приложение-компаньон для настольной игры в кости (*«10 000»* / *Farkle* / *Zilch*). Игроки бросают реальные кости и вводят очки за ход: приложение автоматически считает суммы, порог входа в 600 очков, ступени, правило 3 промахов, каскадный сброс очков при равенстве и победу при **ровно 10 000 очках**.

- **Ультралёгкое**: ~50 КБ, написано на чистой Android Java без внешних зависимостей.
- **Приватность прежде всего**: **ноль разрешений Android**, без рекламы, без трекинга, 100% офлайн.
- **Свободное ПО**: открытый исходный код под лицензией GNU GPL v3.

---

## 📥 Скачать и установить APK

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/badge/%D0%A1%D0%BA%D0%B0%D1%87%D0%B0%D1%82%D1%8C%20APK-GitHub%20Releases-167D68?style=for-the-badge&logo=android&logoColor=white" alt="Скачать APK на GitHub Releases">
  </a>
</p>

### Прямая установка на Android
1. Откройте страницу **[Releases](https://github.com/furcy75/Dice10k/releases/latest)** и скачайте `Dice10K-v*.apk`.
2. Нажмите на скачанный файл APK на телефоне.
3. При запросе Android разрешите установку из этого источника (*«Установка неизвестных приложений»*).
4. *(Необязательно)* Проверьте целостность файла по контрольной сумме `.sha256`.

### Установка через ADB (компьютер)
```sh
adb install -r Dice10K-v1.2.0.apk
```

---

## 📱 Предпросмотр

<p align="center">
  <img src="./screenshots/accueil.svg" alt="Главный экран Dice10K" width="235">
  <img src="./screenshots/partie.svg" alt="Таблица счёта и ввод ходов" width="235">
  <img src="./screenshots/abandon.svg" alt="История партий и удаление" width="235">
</p>

---

## ✨ Возможности

| Функция | Описание |
|---|---|
| **От 2 до 8 игроков** | Быстрый выбор количества игроков и настройка имён. |
| **Полный учёт ходов** | Запись очков, отметка промаха или ручная коррекция (отрицательные очки). |
| **Ступени и правило 3 промахов** | Автоматический учёт промахов по ступеням и снятие ступени на 3-м промахе. |
| **Каскадный сброс очков** | При точном совпадении счёта соперник теряет последний прирост, а новые совпадения обрабатываются по цепочке. |
| **Точная победа на 10 000** | Перебор отменяет ход и засчитывается как промах; при победе партия фиксируется и объявляется победитель. |
| **История и продолжение** | Мгновенное возобновление текущей партии, просмотр ступеней игрока, отмена записей и управление историей. |
| **10 встроенных языков** | Автоопределение языка устройства и переключение в любой момент: **Français, English, Español, Italiano, Deutsch, Português, Nederlands, Русский, 中文, 日本語**. |
| **100% офлайн** | Локальная база данных SQLite, интернет не требуется. |

---

## 📜 Поддерживаемые правила

- **Вход от 600 очков**: наберите минимум **600 очков за один ход**, чтобы войти (или открыть счёт снова после падения до 0 или ниже).
- **Победа ровно на 10 000 очках**: превышение отклоняет очки и считается промахом.
- **Правило 3 промахов**: отметки промахов привязаны к текущей ступени; на 3-м промахе очки ступени снимаются.
- **Равенство и сброс очков**: точное совпадение со счётом соперника снимает его последний успешный ход, каскадно при новых совпадениях.

👉 Полные правила на всех 10 языках доступны в **[REGLES.md](./REGLES.md)**.

---

## 🛠️ Сборка из исходников

### Требования
- **JDK 17** (или 21)
- **Android SDK** с **Android SDK Platform 35**

### Команды
```sh
git clone https://github.com/furcy75/Dice10k.git
cd Dice10k
./gradlew assembleDebug
```

В Windows:
```powershell
.\gradlew.bat assembleDebug
```

Готовый APK находится по пути:
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔒 Конфиденциальность

Dice10K не запрашивает **ни одного разрешения Android** (даже доступа к сети).
Имена игроков, очки и история хранятся исключительно на вашем устройстве в приватной базе SQLite.

---

## 💖 Поддержать проект

Dice10K остаётся **бесплатным, открытым и без рекламы**.
- ⭐ Поставьте **звезду** репозиторию на GitHub;
- 💖 Поддержите через **[GitHub Sponsors](https://github.com/sponsors/furcy75)**;
- 🐛 Сообщайте об ошибках, предлагайте улучшения или помогайте с переводами!

---

## 🤝 Участие в разработке

Мы рады любым вкладам! Подробнее в **[CONTRIBUTING.md](./CONTRIBUTING.md)** или откройте [issue](https://github.com/furcy75/Dice10k/issues) / [pull request](https://github.com/furcy75/Dice10k/pulls).

---

## 📄 Лицензия

Распространяется под лицензией **[GNU General Public License v3.0 (GPL-3.0)](./LICENSE)**.
