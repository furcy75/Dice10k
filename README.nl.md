<p align="center">
  <a href="./README.md"><img src="./screenshots/flags/gb.svg" width="18" height="12" alt="EN"> English</a> ·
  <a href="./README.fr.md"><img src="./screenshots/flags/fr.svg" width="18" height="12" alt="FR"> Français</a> ·
  <a href="./README.es.md"><img src="./screenshots/flags/es.svg" width="18" height="12" alt="ES"> Español</a> ·
  <a href="./README.it.md"><img src="./screenshots/flags/it.svg" width="18" height="12" alt="IT"> Italiano</a> ·
  <a href="./README.de.md"><img src="./screenshots/flags/de.svg" width="18" height="12" alt="DE"> Deutsch</a> ·
  <a href="./README.pt.md"><img src="./screenshots/flags/pt.svg" width="18" height="12" alt="PT"> Português</a> ·
  <strong><img src="./screenshots/flags/nl.svg" width="18" height="12" alt="NL"> Nederlands</strong> ·
  <a href="./README.ru.md"><img src="./screenshots/flags/ru.svg" width="18" height="12" alt="RU"> Русский</a> ·
  <a href="./README.zh.md"><img src="./screenshots/flags/cn.svg" width="18" height="12" alt="ZH"> 中文</a> ·
  <a href="./README.ja.md"><img src="./screenshots/flags/jp.svg" width="18" height="12" alt="JA"> 日本語</a>
</p>

<p align="center">
  <img src="./screenshots/logo.svg" alt="Dice10K Logo" width="88" height="88">
</p>

<h1 align="center">Dice10K</h1>

<p align="center">
  <strong>Een gratis, lichte en 100% offline Android-scorekeeper voor het dobbelspel Tienduizend (Farkle / Zilch).</strong>
</p>

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/github/v/release/furcy75/Dice10k?color=167D68&label=APK&style=flat-square" alt="Laatste release">
  </a>
  <a href="https://github.com/furcy75/Dice10k/releases">
    <img src="https://img.shields.io/github/downloads/furcy75/Dice10k/total?color=167D68&label=Downloads&style=flat-square" alt="Totaal aantal downloads">
  </a>
  <a href="https://github.com/furcy75/Dice10k/actions/workflows/build-release.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/furcy75/Dice10k/build-release.yml?style=flat-square&label=Build" alt="Build-status">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/Licentie-GPL--3.0-blue?style=flat-square" alt="GPL-3.0 Licentie">
  </a>
  <img src="https://img.shields.io/badge/Android-6.0%2B%20(API%2023)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 6.0+">
  <img src="https://img.shields.io/badge/Talen-10-informational?style=flat-square" alt="10 talen: FR, EN, ES, IT, DE, PT, NL, RU, ZH, JA">
</p>

<p align="center">
  <a href="https://github.com/sponsors/furcy75">
    <img src="https://img.shields.io/badge/GitHub%20Sponsors-Steun-EA4AAA?style=flat-square&logo=githubsponsors&logoColor=white" alt="GitHub Sponsors">
  </a>
</p>

<p align="center">
  <a href="#-apk-downloaden-en-installeren">APK downloaden</a> ·
  <a href="#-voorbeeld">Voorbeeld</a> ·
  <a href="#-functies">Functies</a> ·
  <a href="#-ondersteunde-regels">Regels</a> ·
  <a href="#-zelf-compileren">Compileren</a> ·
  <a href="#-bijdragen">Bijdragen</a> ·
  <a href="#-steun-het-project">Steunen</a>
</p>

---

**Dice10K** is de ideale begeleider voor echte dobbelspelletjes aan tafel (*Tienduizend* / *Farkle* / *Zilch*). Spelers gooien echte dobbelstenen en voeren hun punten in: de app houdt automatisch totalen, de instapdrempel van 600 punten, treden, de 3-missers-regel, kettingreacties bij gelijkspel en de overwinning bij **precies 10.000 punten** bij.

- **Ultralicht**: ~50 KB, geschreven in puur native Android Java zonder externe afhankelijkheden.
- **Privacy eerst**: **nul Android-machtigingen**, geen advertenties, geen tracking, 100% offline.
- **Vrije software**: open source onder GNU GPL v3.

---

## 📥 APK downloaden en installeren

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/badge/Download%20nieuwste%20APK-GitHub%20Releases-167D68?style=for-the-badge&logo=android&logoColor=white" alt="Download APK op GitHub Releases">
  </a>
</p>

### Direct installeren op Android
1. Open de pagina **[Releases](https://github.com/furcy75/Dice10k/releases/latest)** en download `Dice10K-v*.apk`.
2. Tik op het gedownloade APK-bestand op je telefoon.
3. Sta indien gevraagd installatie uit deze bron toe (*"Onbekende apps installeren"*).
4. *(Optioneel)* Controleer de bestandsintegriteit met de bijgevoegde `.sha256`-checksum.

### Installeren via ADB (computer)
```sh
adb install -r Dice10K-v1.2.0.apk
```

---

## 📱 Voorbeeld

<p align="center">
  <img src="./screenshots/accueil.svg" alt="Dice10K startscherm" width="235">
  <img src="./screenshots/partie.svg" alt="Scorebord en beurtinvoer" width="235">
  <img src="./screenshots/abandon.svg" alt="Spelgeschiedenis en verwijderbevestiging" width="235">
</p>

---

## ✨ Functies

| Functie | Details |
|---|---|
| **2 tot 8 spelers** | Snelle keuze van het aantal spelers en eigen spelersnamen. |
| **Volledig beurtbeheer** | Voer punten in, registreer een misser of pas handmatige correcties toe (negatieve punten). |
| **Treden & 3-missers-regel** | Automatische bijhouding van kruisjes per trede en verwijdering bij de 3e misser. |
| **Punten stelen in kettingreactie** | Exact gelijkkomen met een tegenstander verwijdert diens laatste winst en verwerkt nieuwe gelijke standen automatisch. |
| **Exacte winst op 10.000** | Over 10.000 telt als misser; bij precies 10.000 eindigt het spel en wordt de winnaar getoond. |
| **Geschiedenis & hervatten** | Direct hervatten van actieve spellen, details per speler, invoer ongedaan maken en spelgeschiedenis beheren. |
| **10 ingebouwde talen** | Past zich automatisch aan de apparaattaal aan en is altijd te wisselen: **Français, English, Español, Italiano, Deutsch, Português, Nederlands, Русский, 中文, 日本語**. |
| **100% offline** | Lokale SQLite-database, geen internet nodig. |

---

## 📜 Ondersteunde regels

- **Instap van 600 punten**: scoor minstens **600 punten in één beurt** om te starten (of te heropenen bij 0 of lager).
- **Exact 10.000 punten om te winnen**: overschrijden weigert de score en telt als misser.
- **3-missers-regel**: kruisjes horen bij de huidige trede; bij de 3e misser worden de punten van die trede verwijderd.
- **Gelijkspel & punten stelen**: op het exacte totaal van een tegenstander komen verwijdert diens laatste geslaagde beurt, met kettingreactie bij nieuwe gelijke standen.

👉 Lees de volledige regels in alle 10 talen in **[REGLES.md](./REGLES.md)**.

---

## 🛠️ Zelf compileren

### Vereisten
- **JDK 17** (of 21)
- **Android SDK** met **Android SDK Platform 35**

### Commando's
```sh
git clone https://github.com/furcy75/Dice10k.git
cd Dice10k
./gradlew assembleDebug
```

Op Windows:
```powershell
.\gradlew.bat assembleDebug
```

De gegenereerde APK staat op:
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔒 Privacy

Dice10K vraagt **nul Android-machtigingen** (zelfs geen internettoegang).
Spelersnamen, scores en geschiedenis blijven uitsluitend op jouw apparaat in een privé SQLite-database.

---

## 💖 Steun het project

Dice10K is en blijft **gratis, open source en advertentievrij**.
- ⭐ Geef deze repository een **ster** op GitHub;
- 💖 Steun via **[GitHub Sponsors](https://github.com/sponsors/furcy75)**;
- 🐛 Meld bugs, stel verbeteringen voor of help met vertalingen!

---

## 🤝 Bijdragen

Bijdragen zijn van harte welkom! Zie **[CONTRIBUTING.md](./CONTRIBUTING.md)** of open een [issue](https://github.com/furcy75/Dice10k/issues) / [pull request](https://github.com/furcy75/Dice10k/pulls).

---

## 📄 Licentie

Uitgebracht onder de **[GNU General Public License v3.0 (GPL-3.0)](./LICENSE)**.
