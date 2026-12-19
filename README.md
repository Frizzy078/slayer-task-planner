# Slayer Task Planner

A RuneLite plugin that reads your current Slayer task and what you own (bank, inventory, equipment),
and tells you how to prepare for it. The panel text is in Dutch.

## Features

- **Where to go**: the best locations for your task, with the teleport and whether you own it.
  Konar tasks only show the area Konar assigned.
  - *Prefer Kourend*: puts the Catacombs of Kourend, Karuulm Slayer Dungeon and Chasm of Fire first.
  - *Use cannon*: puts cannon-friendly spots first and adds the cannon to your inventory list.
- **Gear**: the best item you own in every slot, for the best combat style for the task.
  - Required protection is enforced (earmuffs, nose peg, facemask, mirror shield, leaf-bladed weapons,
    boots of stone, insulated boots, witchwood icon, anti-dragon shield, ...). A slayer helmet counts everywhere.
  - Task bonuses are preferred: demonbane against demons, dragon hunter weapons against dragons,
    salve amulet against undead, keris partisan against kalphites.
- **Attack style**: which attack type (stab/slash/crush, light/standard/heavy) and combat option to pick.
  If a monster is weak to a type (e.g. gargoyles to crush), a weapon that uses it is preferred.
- **Inventory**: required task items, teleport, food, prayer potions, boost potion, antifire/antipoison,
  cannon, an escape teleport and handy items you own.
- **Bank highlight**: everything recommended is outlined in your bank.

The task is read straight from the game; no other plugin is needed. Open your bank once and the plugin
remembers its contents (per account) for later sessions.

## Notes

- Gear is ranked with tier lists, not a full DPS calculation. Use the OSRS Wiki DPS calculator for exact numbers.
- Level and quest requirements of gear are not checked.
- Tasks without specific data get general gear advice.
