<p align="center">
  <a href="./README.md"><img src="./screenshots/flags/gb.svg" width="18" height="12" alt="EN"> English</a> ·
  <a href="./README.fr.md"><img src="./screenshots/flags/fr.svg" width="18" height="12" alt="FR"> Français</a> ·
  <a href="./README.es.md"><img src="./screenshots/flags/es.svg" width="18" height="12" alt="ES"> Español</a> ·
  <a href="./README.it.md"><img src="./screenshots/flags/it.svg" width="18" height="12" alt="IT"> Italiano</a> ·
  <a href="./README.de.md"><img src="./screenshots/flags/de.svg" width="18" height="12" alt="DE"> Deutsch</a> ·
  <strong><img src="./screenshots/flags/pt.svg" width="18" height="12" alt="PT"> Português</strong> ·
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
  <strong>Um marcador de pontos Android gratuito, leve e 100% offline para o Jogo dos 10.000 (Farkle / Zilch).</strong>
</p>

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/github/v/release/furcy75/Dice10k?color=167D68&label=APK&style=flat-square" alt="Última versão">
  </a>
  <a href="https://github.com/furcy75/Dice10k/releases">
    <img src="https://img.shields.io/github/downloads/furcy75/Dice10k/total?color=167D68&label=Downloads&style=flat-square" alt="Total de downloads">
  </a>
  <a href="https://github.com/furcy75/Dice10k/actions/workflows/build-release.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/furcy75/Dice10k/build-release.yml?style=flat-square&label=Build" alt="Status do build">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/Licen%C3%A7a-GPL--3.0-blue?style=flat-square" alt="Licença GPL-3.0">
  </a>
  <img src="https://img.shields.io/badge/Android-6.0%2B%20(API%2023)-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 6.0+">
  <img src="https://img.shields.io/badge/Idiomas-10-informational?style=flat-square" alt="10 idiomas: FR, EN, ES, IT, DE, PT, NL, RU, ZH, JA">
</p>

<p align="center">
  <a href="https://github.com/sponsors/furcy75">
    <img src="https://img.shields.io/badge/GitHub%20Sponsors-Apoiar-EA4AAA?style=flat-square&logo=githubsponsors&logoColor=white" alt="GitHub Sponsors">
  </a>
</p>

<p align="center">
  <a href="#-baixar-e-instalar-o-apk">Baixar APK</a> ·
  <a href="#-prévia">Prévia</a> ·
  <a href="#-recursos">Recursos</a> ·
  <a href="#-regras-suportadas">Regras</a> ·
  <a href="#-compilar-a-partir-do-código-fonte">Compilar</a> ·
  <a href="#-contribuir">Contribuir</a> ·
  <a href="#-apoiar-o-projeto">Apoiar</a>
</p>

---

**Dice10K** é um aplicativo complementar para partidas reais de dados (*Jogo dos 10.000* / *Farkle* / *Zilch*). Os jogadores lançam dados físicos e registram os pontos do turno: o aplicativo gerencia automaticamente os totais, a abertura de 600 pontos, os patamares, a regra das 3 falhas, o roubo de pontos em cascata em empates exatos e a vitória com **exatamente 10.000 pontos**.

- **Ultraleve**: ~50 KB, escrito em Java Android nativo sem dependências externas.
- **Privacidade em primeiro lugar**: **zero permissões Android**, sem anúncios, sem rastreamento, 100% offline.
- **Software livre**: código aberto sob licença GNU GPL v3.

---

## 📥 Baixar e instalar o APK

<p align="center">
  <a href="https://github.com/furcy75/Dice10k/releases/latest">
    <img src="https://img.shields.io/badge/Baixar%20APK%20mais%20recente-GitHub%20Releases-167D68?style=for-the-badge&logo=android&logoColor=white" alt="Baixar APK no GitHub Releases">
  </a>
</p>

### Instalação direta no Android
1. Abra a página de **[Releases](https://github.com/furcy75/Dice10k/releases/latest)** e baixe `Dice10K-v*.apk`.
2. Toque no APK baixado no seu celular.
3. Se o Android solicitar, permita a instalação desta fonte (*"Instalar apps desconhecidos"*).
4. *(Opcional)* Verifique a integridade do arquivo usando o checksum `.sha256` incluído em cada versão.

### Instalação via ADB (computador)
```sh
adb install -r Dice10K-v1.2.0.apk
```

---

## 📱 Prévia

<p align="center">
  <img src="./screenshots/accueil.svg" alt="Tela inicial do Dice10K" width="235">
  <img src="./screenshots/partie.svg" alt="Placar e registro de turnos" width="235">
  <img src="./screenshots/abandon.svg" alt="Histórico de partidas e confirmação de exclusão" width="235">
</p>

---

## ✨ Recursos

| Recurso | Detalhes |
|---|---|
| **2 a 8 jogadores** | Seleção rápida da quantidade de jogadores e nomes personalizados. |
| **Controle completo de turnos** | Registre pontos, marque uma falha ou aplique correções manuais (pontos negativos). |
| **Patamares e regra das 3 falhas** | Controle automático de marcas por patamar e remoção automática na 3ª falha. |
| **Roubo de pontos em cascata** | Atingir exatamente o total de um adversário remove o último ganho dele e resolve novos empates em cascata com resumo. |
| **Vitória exata em 10.000** | Ultrapassar 10.000 cancela o turno e conta como falha; vencer encerra a partida e exibe o vencedor. |
| **Histórico e retomada** | Retomada instantânea de partidas ativas, detalhes por jogador, desfazer lançamentos e gerenciamento do histórico. |
| **10 idiomas integrados** | Detecta automaticamente o idioma do dispositivo e permite trocar a qualquer momento: **Français, English, Español, Italiano, Deutsch, Português, Nederlands, Русский, 中文, 日本語**. |
| **100% offline** | Banco de dados SQLite local, sem necessidade de internet. |

---

## 📜 Regras suportadas

- **Abertura com 600 pontos**: marque pelo menos **600 pontos em um turno** para entrar (ou reabrir se cair para 0 ou menos).
- **Vitória exata em 10.000 pontos**: ultrapassar 10.000 recusa a pontuação e conta como falha.
- **Regra das 3 falhas**: as marcas pertencem ao patamar atual; na 3ª falha, os pontos daquele patamar são removidos.
- **Empates e roubo de pontos**: igualar exatamente o total de um adversário remove seu último ganho bem-sucedido, em cascata se surgirem novos empates.

👉 Leia as regras completas nos 10 idiomas em **[REGLES.md](./REGLES.md)**.

---

## 🛠️ Compilar a partir do código-fonte

### Pré-requisitos
- **JDK 17** (ou 21)
- **Android SDK** com **Android SDK Platform 35**

### Comandos
```sh
git clone https://github.com/furcy75/Dice10k.git
cd Dice10k
./gradlew assembleDebug
```

No Windows:
```powershell
.\gradlew.bat assembleDebug
```

O APK gerado estará em:
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔒 Privacidade

O Dice10K solicita **zero permissões Android** (nem mesmo acesso à rede).
Nomes, pontuações e histórico permanecem estritamente no seu dispositivo em um banco SQLite privado. O botão *"Apoiar o projeto"* apenas abre seu navegador padrão se você optar por tocá-lo.

---

## 💖 Apoiar o projeto

O Dice10K é e continuará sendo **gratuito, open source e sem anúncios**.
- ⭐ Dê uma **estrela** ao repositório no GitHub;
- 💖 Apoie via **[GitHub Sponsors](https://github.com/sponsors/furcy75)**;
- 🐛 Reporte bugs, sugira melhorias ou ajude nas traduções!

---

## 🤝 Contribuir

Contribuições são muito bem-vindas! Veja **[CONTRIBUTING.md](./CONTRIBUTING.md)** ou abra uma [issue](https://github.com/furcy75/Dice10k/issues) / [pull request](https://github.com/furcy75/Dice10k/pulls).

---

## 📄 Licença

Distribuído sob a **[GNU General Public License v3.0 (GPL-3.0)](./LICENSE)**.
