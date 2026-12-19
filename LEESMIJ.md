# Slayer Task Planner (RuneLite plugin)

Kijkt naar je huidige slayer task en naar je bank, inventory en equipment, en vertelt je (de teksten in de plugin zijn Engels):

- **Waar**: de beste plekken voor de task, met teleport (en of je die teleport hebt).
  Konar-task? Dan alleen de plek die Konar wil.
  Optie **Liefst in Kourend**: Catacombs of Kourend, Karuulm Slayer Dungeon en Chasm of Fire gaan bovenaan.
  Optie **Cannon gebruiken**: plekken waar een cannon mag gaan bovenaan en de cannon staat in je inventaris.
- **Gear**: per slot het beste dat je hebt, voor de beste stijl (melee/ranged/magic).
  Verplichte items (earmuffs, nose peg, facemask, mirror shield, leaf-bladed wapen, boots of stone,
  anti-dragon shield, ...) worden afgedwongen; slayer helm telt overal mee.
  Sterk-tegen-dit-monster gaat voor: Arclight/Emberlight tegen demonen, dragon hunter tegen draken,
  salve amulet tegen undead, keris tegen kalphites.
- **Attack style**: welk aanvalstype (stab/slash/crush, light/standard/heavy) en welke combat-optie
  (Aggressive/Accurate/Rapid/autocast). Is het monster ergens zwak voor (bijv. gargoyles: crush), dan krijgt
  een wapen dat dat kan voorrang.
- **Inventaris**: verplichte task-items, teleport, food, prayer pots, boost-potion, antifire/antipoison,
  cannon, terug-teleport en handige items (bonecrusher, herb sack, ...).
- De aangeraden spullen krijgen een **kader in je bank**.

## Starten

Zelfde manier als Bank to Patch (zie de LEESMIJ daar voor het eenmalig opslaan van je Jagex-login).
In Terminal, vanuit deze map:

    ./start-plugin.sh

Gebruikt de Java uit `../farm-run-planner/.tools`.

## Gebruik

1. Klik rechts in de zijbalk op het rode **S**-icoon. De plugin leest je task zelf uit het spel.
2. Open je bank één keer. Daarna onthoudt de plugin je bank, ook na een herstart.
3. Bovenaan kun je een andere task kiezen (vooruit plannen) of een stijl forceren.

Instellingen (moersleutel -> Slayer Task Planner): Kourend-voorkeur, cannon, aantal food en prayer pots,
bank-markering en kleur.

## Live gebruiken: insturen bij de Plugin Hub

Zie `PLUGIN-HUB.md` voor de stappen. Na goedkeuring installeer je hem gewoon in je normale RuneLite.

## Bekende beperkingen

- Geen echte DPS-berekening: gear komt uit tier-lijsten (beste eerst). Voor exacte vergelijkingen: de
  DPS-calculator op de OSRS Wiki.
- Level- en quest-eisen van gear worden niet gecontroleerd (wat in je bank ligt kun je meestal dragen).
- Zwaktes (stab/slash/crush, elementen) staan er alleen in waar ze zeker zijn; uit te breiden in `TaskData.java`.
- Runes in een rune pouch en charges (blowpipe, trident) worden niet geteld.
- Tasks die niet in de lijst staan krijgen algemeen advies (beste gear, geen locaties).
