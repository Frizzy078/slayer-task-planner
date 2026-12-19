# Insturen bij de RuneLite Plugin Hub

Dezelfde route als bij Bank to Patch. Je hebt een GitHub-account nodig (Frizzy078).

## 1. Eigen repository op GitHub

1. Ga naar https://github.com/new
2. Naam: `slayer-task-planner`, zet hem op **Public**. Vink niets extra's aan (geen README, geen licentie:
   die staan al in deze map).
3. Klik **Create repository**.
4. In Terminal, vanuit deze map (`slayer-planner`):

       git remote add origin https://github.com/Frizzy078/slayer-task-planner.git
       git push -u origin main

5. Kopieer de volledige commit-hash (40 tekens):

       git rev-parse HEAD

## 2. Pull request naar runelite/plugin-hub

1. Ga naar https://github.com/runelite/plugin-hub en klik **Fork** (heb je al een fork van Bank to Patch,
   gebruik die en klik daar eerst **Sync fork**).
2. Maak in je fork een nieuwe branch, bijvoorbeeld `slayer-task-planner`.
3. Maak het bestand `plugins/slayer-task-planner` met precies deze inhoud (vul je hash in):

       repository=https://github.com/Frizzy078/slayer-task-planner.git
       commit=<de 40-tekens hash uit stap 1.5>

4. Commit, en klik **Contribute -> Open pull request** naar `runelite/plugin-hub` (branch `master`).
5. Korte beschrijving, bijvoorbeeld:
   *Reads your current Slayer task and your bank, and shows the best gear you own, attack style, inventory
   and location (with Catacombs of Kourend / cannon options). Bank items are highlighted.*

## 3. Wachten op de controle

- Onder de pull request draait een build. Een rood kruisje: klik **Details**, lees de fout, pas de code aan,
  push opnieuw en zet de nieuwe hash in `commit=` in dezelfde pull request.
- Een reviewer van RuneLite controleert de plugin op de regels van Jagex. Dat kan dagen tot weken duren.
- Na het mergen: RuneLite -> Plugin Hub (puzzelstukje-icoon) -> zoek **Slayer Task Planner** -> Install.
  Daarna werkt hij gewoon in je normale RuneLite via de Jagex Launcher.

## Later een update

Push je wijziging naar je eigen repository, en zet in je fork de nieuwe hash in `plugins/slayer-task-planner`
(nieuwe pull request, net als hierboven).
