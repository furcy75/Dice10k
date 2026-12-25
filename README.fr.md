<p align="center">
  <a href="./README.md"><img src="./screenshots/flags/gb.svg" width="18" height="12" alt="EN"> English</a> ·
  <strong><img src="./screenshots/flags/fr.svg" width="18" height="12" alt="FR"> Français</strong> ·
  <a href="./README.es.md"><img src="./screenshots/flags/es.svg" width="18" height="12" alt="ES"> Español</a> ·
  <a href="./README.it.md"><img src="./screenshots/flags/it.svg" width="18" height="12" alt="IT"> Italiano</a> ·
  <a href="./README.de.md"><img src="./screenshots/flags/de.svg" width="18" height="12" alt="DE"> Deutsch</a> ·
  <a href="./README.pt.md"><img src="./screenshots/flags/pt.svg" width="18" height="12" alt="PT"> Português</a> ·
  <a href="./README.nl.md"><img src="./screenshots/flags/nl.svg" width="18" height="12" alt="NL"> Nederlands</a> ·
  <a href="./README.ru.md"><img src="./screenshots/flags/ru.svg" width="18" height="12" alt="RU"> Русский</a> ·
  <a href="./README.zh.md"><img src="./screenshots/flags/cn.svg" width="18" height="12" alt="ZH"> 中文</a> ·
  <a href="./README.ja.md"><img src="./screenshots/flags/jp.svg" width="18" height="12" alt="JA"> 日本語</a>
</p>

<p align="center">
  <img src="./screenshots/logo.svg" alt="Logo Dice10K" width="88" height="88">
</p>

<h1 align="center">Dice10K</h1>

<p align="center">
  <strong>L’application Android libre, légère et 100 % hors ligne pour suivre vos parties du jeu des 10 000.</strong>
</p>

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/github/v/release/furcy75/Dice10k?color=167D68&label=APK&style=flat-square" alt="Dernière release">
  </a>
  <a href="https://github.com/furcy75/Dice10k/releases">
    <img src="https://img.shields.io/github/downloads/furcy75/Dice10k/total?color=167D68&label=T%C3%A9l%C3%A9chargements&style=flat-square" alt="Nombre total de téléchargements">
  </a>
  <a href="https://github.com/furcy75/Dice10k/actions/workflows/build-release.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/furcy75/Dice10k/build-release.yml?style=flat-square&label=Build" alt="Statut du build">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/Licence-GPL--3.0-blue?style=flat-square" alt="Licence GPL-3.0">
  </a>
  <img src="https://img.shields.io/badge/Android-6.0%2B%20(API%2023)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 6.0+">
  <img src="https://img.shields.io/badge/Langues-10-informational?style=flat-square" alt="10 langues : FR, EN, ES, IT, DE, PT, NL, RU, ZH, JA">
</p>

<p align="center">
  <a href="https://github.com/sponsors/furcy75">
    <img src="https://img.shields.io/badge/GitHub%20Sponsors-Soutenir-EA4AAA?style=flat-square&logo=githubsponsors&logoColor=white" alt="GitHub Sponsors">
  </a>
</p>

<p align="center">
  <a href="#-télécharger-et-installer-lapk">Télécharger l’APK</a> ·
  <a href="#-aperçu">Aperçu</a> ·
  <a href="#-fonctionnalités">Fonctionnalités</a> ·
  <a href="#-règles-prises-en-charge">Règles</a> ·
  <a href="#-compiler-depuis-les-sources">Compiler</a> ·
  <a href="#-contribuer">Contribuer</a> ·
  <a href="#-soutenir-le-projet">Soutenir</a>
</p>

---

**Dice10K** accompagne vos parties réelles de dés (jeu des 10 000 / *Farkle* / *Zilch*) autour de la table. Les joueurs lancent de vrais dés et saisissent leurs points : l’application gère automatiquement les totaux, l’ouverture à 600 points, les paliers, les 3 échecs, le vol de points en cascade et la victoire à exactement **10 000 points**.

- **Ultra-léger** : ~50 Ko, écrit en Java Android natif sans aucune dépendance externe.
- **Respectueux de la vie privée** : **zéro permission système**, zéro publicité, zéro pistage, 100 % hors ligne.
- **Logiciel libre** : code source ouvert sous licence GNU GPL v3.

---

## 📥 Télécharger et installer l’APK

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/badge/T%C3%A9l%C3%A9charger%20le%20dernier%20APK-GitHub%20Releases-167D68?style=for-the-badge&logo=android&logoColor=white" alt="Télécharger l'APK sur GitHub Releases">
  </a>
</p>

### Installation directe sur Android
1. Rendez-vous sur la page **[Releases](https://github.com/furcy75/Dice10k/releases/latest)** et téléchargez le fichier `Dice10K-v*.apk`.
2. Ouvrez le fichier téléchargé depuis votre téléphone.
3. Si Android le demande, autorisez l’installation d’applications depuis cette source (*« Sources inconnues »*).
4. *(Optionnel)* Vérifiez l’intégrité du fichier grâce à son empreinte `.sha256` jointe à chaque release.

### Installation via ADB (ordinateur)
```sh
adb install -r Dice10K-v1.2.0.apk
```

---

## 📱 Aperçu

<p align="center">
  <img src="./screenshots/accueil.svg" alt="Écran d’accueil de Dice10K" width="235">
  <img src="./screenshots/partie.svg" alt="Tableau des scores et saisie des tours" width="235">
  <img src="./screenshots/abandon.svg" alt="Historique et suppression d’une partie" width="235">
</p>

---

## ✨ Fonctionnalités

| Fonctionnalité | Détail |
|---|---|
| **2 à 8 joueurs** | Choix rapide du nombre de joueurs et personnalisation des noms. |
| **Suivi complet des tours** | Saisie d’un score, enregistrement d’un échec ou correction manuelle (points négatifs). |
| **Paliers & 3 échecs** | Suivi automatique des croix par palier et retrait automatique du palier au 3e échec. |
| **Vol de points en cascade** | En cas d’égalité exacte, retrait du dernier gain de l’adversaire et résolution en cascade avec récapitulatif détaillé. |
| **Victoire à 10 000 exacts** | Dépassement refusé et compté comme échec ; clôture propre de la partie avec affichage du vainqueur. |
| **Historique & reprise** | Reprise instantanée de la partie en cours, consultation du détail par joueur, annulation d’une saisie et gestion des anciennes parties. |
| **10 langues intégrées** | Détection automatique de la langue du téléphone + sélecteur drapeau : **Français, English, Español, Italiano, Deutsch, Português, Nederlands, Русский, 中文, 日本語**. |
| **100 % hors ligne** | Base SQLite locale, aucune connexion requise. |

---

## 📜 Règles prises en charge

- **Ouverture à 600 points** : il faut marquer au moins **600 points en un tour** pour entrer dans la partie (ou rouvrir si le score retombe à 0 ou moins).
- **Victoire exacte à 10 000 points** : dépasser 10 000 annule les points du tour et compte comme un échec.
- **Règle des 3 échecs** : les croix sont attachées au palier en cours ; au 3e échec sur ce palier, son gain est retiré.
- **Égalité & vol de points** : rejoindre exactement le total d’un adversaire lui retire son dernier gain réussi, en cascade si une nouvelle égalité survient (un même gain ne peut être retiré qu’une seule fois).

👉 Consultez les règles détaillées dans les 10 langues dans **[REGLES.md](./REGLES.md)**.

---

## 🛠️ Compiler depuis les sources

### Prérequis
- **JDK 17** (ou 21)
- **Android SDK** avec **Android SDK Platform 35**

### Commandes
```sh
git clone https://github.com/furcy75/Dice10k.git
cd Dice10k
./gradlew assembleDebug
```

Sous Windows :
```powershell
.\gradlew.bat assembleDebug
```

L’APK généré se trouve dans :
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔒 Confidentialité

Dice10K ne demande **aucune permission Android** (même pas l’accès à Internet).
Les noms des joueurs, les scores et l’historique restent stockés uniquement dans la base de données locale de l’appareil. Le bouton *« Soutenir le projet »* ouvre simplement votre navigateur par défaut si vous choisissez de cliquer dessus.

---

## 💖 Soutenir le projet

Dice10K est et restera **gratuit, libre et sans publicité**.
Si l’application anime vos soirées dés et que vous souhaitez encourager son développement :

- ⭐ Mettre une **étoile** sur ce dépôt GitHub ;
- 💖 Soutenir via **[GitHub Sponsors](https://github.com/sponsors/furcy75)** ;
- 🐛 Signaler un bug, proposer une amélioration ou aider aux traductions !

---

## 🤝 Contribuer

Toutes les contributions sont les bienvenues ! Consultez **[CONTRIBUTING.md](./CONTRIBUTING.md)** ou ouvrez une [issue](https://github.com/furcy75/Dice10k/issues) / [pull request](https://github.com/furcy75/Dice10k/pulls).

---

## 📄 Licence

Distribué sous licence **[GNU General Public License v3.0 (GPL-3.0)](./LICENSE)**.
