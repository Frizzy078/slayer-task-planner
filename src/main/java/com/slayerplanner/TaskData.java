package com.slayerplanner;

import static com.slayerplanner.AttackType.*;
import static com.slayerplanner.Style.MAGIC;
import static com.slayerplanner.Style.MELEE;
import static com.slayerplanner.Style.RANGED;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Alle slayer tasks die de planner kent. Namen zijn zoals de game/Slayer-plugin ze noemt.
 * Locaties staan in volgorde van "meest gebruikt / beste" eerst.
 */
public final class TaskData
{
	private TaskData()
	{
	}

	// ------------------------------------------------------------------ teleport-items
	private static final String DRAMEN = "Dramen staff";
	private static final String LUNAR = "Lunar staff";
	private static final String SLAYER_RING = "re:Slayer ring \\((\\d|eternal)\\)";
	private static final String GAMES = "re:Games necklace\\(\\d\\)";
	private static final String GLORY = "re:Amulet of glory ?\\(t?\\d\\)";
	private static final String DIGSITE = "re:Digsite pendant \\(\\d\\)";
	private static final String XERIC = "Xeric's talisman";

	// ------------------------------------------------------------------ locaties
	static final Location CATACOMBS = Location.of("Catacombs of Kourend").kourend().multi()
		.note("Geen cannon. Monsters die botten droppen geven bij een kill wat prayer terug, en je krijgt ancient shards en dark totem-stukken.")
		.tele("Kourend Castle-teleport of Book of the dead; ingang bij het standbeeld midden in Great Kourend.",
			"Kourend castle teleport", "Book of the dead", XERIC);
	static final Location KARUULM = Location.of("Karuulm Slayer Dungeon").kourend()
		.note("Hete vloer: boots of stone, granite boots of boots of brimstone verplicht.")
		.tele("Rada's blessing 3/4 (Mount Karuulm) of fairy ring CIR.", "re:Rada's blessing [34]", DRAMEN, LUNAR);
	static final Location CHASM = Location.of("Chasm of Fire").kourend()
		.note("Demonen in Great Kourend, geen cannon.")
		.tele("Xeric's talisman of fairy ring; zie de OSRS Wiki voor de route.", XERIC, DRAMEN, LUNAR);
	static final Location SLAYER_TOWER = Location.of("Slayer Tower (Morytania)")
		.tele("Slayer ring (Slayer Tower) of fairy ring CKS.", SLAYER_RING, DRAMEN, LUNAR);
	static final Location STRONGHOLD_CAVE = Location.of("Stronghold Slayer Cave").cannon()
		.tele("Slayer ring (Stronghold Slayer Cave); ingang bij Nieve in de Gnome Stronghold.", SLAYER_RING, "Royal seed pod");
	static final Location TAVERLEY = Location.of("Taverley Dungeon").cannon()
		.tele("Falador-teleport en naar Taverley lopen, of house-portal.", "Falador teleport", GAMES);
	static final Location BRIMHAVEN = Location.of("Brimhaven Dungeon")
		.note("Toegang kost 875 coins (gratis met Karamja gloves 4).")
		.tele("Amulet of glory (Karamja) en lopen, of fairy ring CKR.", GLORY, DRAMEN, LUNAR);
	static final Location FREM = Location.of("Fremennik Slayer Dungeon")
		.tele("Fairy ring AJR, of Rellekka (enchanted lyre).", DRAMEN, LUNAR, "re:Enchanted lyre\\(\\d\\)");
	static final Location KALPHITE_LAIR = Location.of("Kalphite Lair").cannon()
		.note("De eerste keer een rope nodig om af te dalen.")
		.tele("Fairy ring BIQ (Kalphite Lair).", DRAMEN, LUNAR);
	static final Location KALPHITE_CAVE = Location.of("Kalphite Cave (Desert)").cannon()
		.tele("Desert amulet / Nardah en lopen; zie wiki.", "re:Desert amulet [2-4]");
	static final Location LIGHTHOUSE = Location.of("Lighthouse (dagannoth)").cannon()
		.note("Horror from the Deep nodig.")
		.tele("Fairy ring ALP en lopen.", DRAMEN, LUNAR);
	static final Location WATERBIRTH = Location.of("Waterbirth Island Dungeon").multi()
		.note("Alleen? Neem een pet rock en thrown axe mee voor de deuren.")
		.tele("Boot vanaf Rellekka (enchanted lyre / fairy ring AJR).", "re:Enchanted lyre\\(\\d\\)", DRAMEN, LUNAR);
	static final Location SMOKE_DUNGEON = Location.of("Smoke Dungeon (Pollnivneach)").cannon()
		.note("Facemask of slayer helm verplicht.")
		.tele("Pollnivneach-teleport (tablet/house portal).", "Pollnivneach teleport");
	static final Location SMOKE_DEVIL_DUNGEON = Location.of("Smoke Devil Dungeon").cannon().multi()
		.note("Facemask of slayer helm verplicht. Erg goed met cannon.")
		.tele("Fairy ring BKP (bij Castle Wars) en lopen.", DRAMEN, LUNAR);
	static final Location GWD = Location.of("God Wars Dungeon").multi()
		.note("70 Strength/Agility/Ranged nodig per kamer; houd je god-items aan tegen agressie.")
		.tele("Trollheim-teleport of Ghommal's hilt (God Wars).", "Trollheim teleport", "re:Ghommal's hilt [2-6]");
	static final Location ASGARNIAN_ICE = Location.of("Asgarnian Ice Dungeon (wyvern-deel)")
		.tele("Fairy ring AIQ (Mudskipper Point) en lopen.", DRAMEN, LUNAR);
	static final Location WYVERN_CAVE = Location.of("Fossil Island Wyvern Cave")
		.note("Bone Voyage nodig.")
		.tele("Digsite pendant (Fossil Island) of mushtree.", DIGSITE);
	static final Location LITHKREN = Location.of("Lithkren Vault")
		.note("Dragon Slayer II nodig.")
		.tele("Digsite pendant (Lithkren).", DIGSITE);
	static final Location ANCIENT_CAVERN = Location.of("Ancient Cavern")
		.note("Barbarian Firemaking-training nodig (whirlpool in Baxtorian Falls).")
		.tele("Games necklace (Barbarian Outpost) en de whirlpool in.", GAMES);
	static final Location KRAKEN_COVE = Location.of("Kraken Cove")
		.tele("Fairy ring AKQ (Piscatoris) en naar het noorden.", DRAMEN, LUNAR);
	static final Location MOS_LE_HARMLESS = Location.of("Mos Le'Harmless Cave")
		.note("Cabin Fever nodig.")
		.tele("Mos Le'Harmless-teleport (tablet) of Ectophial + boot.", "Mos le'harmless teleport", "Ectophial");
	static final Location ZANARIS = Location.of("Zanaris")
		.tele("Fairy ring BKS/ Zanaris met Dramen of Lunar staff.", DRAMEN, LUNAR);
	static final Location LIZARD_CANYON = Location.of("Lizardman Canyon / Settlement").kourend()
		.tele("Xeric's talisman of fairy ring; zie wiki.", XERIC, DRAMEN, LUNAR);
	static final Location LIZARD_CAVES = Location.of("Lizardman Caves (shamans)").kourend()
		.note("Shamans: spawns ontwijken door te bewegen, acid = gif.")
		.tele("Xeric's talisman (Xeric's Glade) en lopen.", XERIC);
	static final Location DEATH_PLATEAU = Location.of("Death Plateau").cannon()
		.tele("Games necklace (Burthorpe) en omhoog lopen, of Trollheim-teleport.", GAMES, "Trollheim teleport");
	static final Location STRONGHOLD_SECURITY = Location.of("Stronghold of Security")
		.note("Ankou op de 4e verdieping.")
		.tele("Loop vanaf Barbarian Village (Edgeville / Varrock).", "Varrock teleport");
	static final Location MOURNER_TUNNELS = Location.of("Mourner Tunnels")
		.note("Mourning's End Part II nodig.")
		.tele("Ardougne-teleport / Ardougne cloak en lopen.", "Ardougne teleport", "re:Ardougne cloak [1-4]");
	static final Location IORWERTH = Location.of("Iorwerth Dungeon (Prifddinas)")
		.note("Song of the Elves nodig.")
		.tele("Teleport crystal (Prifddinas).", "re:Teleport crystal \\(\\d\\)", "Eternal teleport crystal");
	static final Location WATERFALL = Location.of("Waterfall Dungeon")
		.note("Waterfall Quest nodig.")
		.tele("Games necklace (Barbarian Outpost) en lopen.", GAMES);
	static final Location LUNAR_ISLE = Location.of("Lunar Isle")
		.note("Lunar Diplomacy nodig; seal of passage of Moonclan-uitrusting (tot je Dream Mentor hebt).")
		.tele("Lunar-spellbook (Moonclan) of house portal.");
	static final Location MOR_UL_REK = Location.of("Mor Ul Rek (TzHaar)")
		.note("Fire cape nodig voor Mor Ul Rek; je kunt ook de Fight Caves als task doen.")
		.tele("Karamja gloves / fairy ring BLP.", DRAMEN, LUNAR);
	static final Location KILLERWATT_PLANE = Location.of("Killerwatt Plane")
		.note("Ernest the Chicken nodig; via Draynor Manor.")
		.tele("Amulet of glory (Draynor Village) en lopen.", GLORY);
	static final Location BRINE_CAVERN = Location.of("Brine Rat Cavern")
		.note("Olaf's Quest nodig; graaf met een spade bij de rotsen.")
		.tele("Fairy ring AJR / Rellekka en zuidwaarts lopen.", DRAMEN, LUNAR);
	static final Location JORMUNGAND = Location.of("Jormungand's Prison")
		.note("The Fremennik Exiles nodig; basilisk knights (Konar/Nieve-unlock).")
		.tele("Enchanted lyre / boot naar het eiland.", "re:Enchanted lyre\\(\\d\\)");
	static final Location DESERT = Location.of("Kharidian Desert (bij Nardah)")
		.tele("Desert amulet / Nardah-teleport en lopen.", "re:Desert amulet [2-4]");
	static final Location EVIL_CHICKEN = Location.of("Evil Chicken's Lair (Zanaris)")
		.tele("Fairy ring / Zanaris en een raw chicken op het shrine.", DRAMEN, LUNAR);

	private static final List<TaskInfo> TASKS = new ArrayList<>();

	static
	{
		// ---------------------------------------------------------------- hoge tasks
		add(t("Aberrant spectres").alias("Aberrant spectre", "Deviant spectres").styles(MELEE, RANGED, MAGIC)
			.prayer("Protect from Magic")
			.requireAll(Slot.HEAD, "Nose peg tegen hun stank", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Nose peg"))
			.loc(CATACOMBS.note("Deviant spectres (60 slayer), multi. Geen cannon."),
				STRONGHOLD_CAVE, SLAYER_TOWER));

		add(demon(t("Abyssal demons").alias("Abyssal demon").styles(MELEE)
			.prayer("Protect from Melee")
			.loc(CATACOMBS.note("Beste plek: multi, veel abyssal demons, prayer terug van de ashes. Geen cannon."),
				SLAYER_TOWER)
			.tip("Een whip of tentacle is prima; demonbane (Arclight/Emberlight) doet extra schade.")));

		add(dragon(t("Adamant dragons").styles(RANGED, MELEE)
			.prayer("Protect from Magic")
			.dragonfire().poison()
			.loc(LITHKREN)
			.tip("Dragon hunter-wapen is hier veel sterker. Ruby bolts (e) werken goed.")));

		add(undead(t("Ankou").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, geen cannon."), STRONGHOLD_SECURITY)));

		add(t("Aviansie").alias("Aviansies").styles(RANGED).prayer("Protect from Missiles")
			.loc(GWD.note("Armadyl- en Bandos-gebied; 70 Agility of 70 Strength."))
			.tip("Ze vliegen: alleen ranged of magic raakt ze."));

		add(t("Banshees").alias("Banshee", "Twisted banshees").styles(MELEE).prayer("Protect from Magic")
			.requireAll(Slot.HEAD, "Earmuffs tegen hun gil", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Earmuffs"))
			.loc(CATACOMBS.note("Twisted banshees, multi."), SLAYER_TOWER.note("Begane grond.")));

		add(t("Basilisks").alias("Basilisk", "Basilisk knights").styles(MELEE).prayer("Protect from Melee")
			.requireAll(Slot.SHIELD, "Mirror shield tegen hun blik", Gear.of("V's shield"), Gear.of("Mirror shield"))
			.loc(FREM, JORMUNGAND));

		add(demon(t("Black demons").alias("Black demon").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, geen cannon."), TAVERLEY, CHASM, BRIMHAVEN)));

		add(dragon(t("Black dragons").alias("Black dragon", "Brutal black dragons").styles(MELEE, RANGED)
			.prayer("Protect from Melee").dragonfire()
			.loc(TAVERLEY.note("Ook baby black dragons; die tellen mee."), CATACOMBS.note("Brutal black dragons (77 slayer): ranged of magic."),
				EVIL_CHICKEN)));

		add(t("Bloodveld").alias("Bloodvelds", "Mutated bloodveld").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Mutated bloodveld, multi."), STRONGHOLD_CAVE, SLAYER_TOWER, GWD.note("Mutated bloodveld in het Zamorak-gebied.")));

		add(dragon(t("Blue dragons").alias("Blue dragon", "Brutal blue dragons").styles(MELEE, RANGED)
			.prayer("Protect from Melee").dragonfire()
			.loc(TAVERLEY, CATACOMBS.note("Brutal blue dragons: ranged of magic."))));

		add(t("Brine rats").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Spade", "om de cave in te graven", "Spade")
			.loc(BRINE_CAVERN));

		add(dragon(t("Bronze dragons").styles(MELEE).prayer("Protect from Melee").dragonfire()
			.loc(CATACOMBS, BRIMHAVEN)));
		add(dragon(t("Iron dragons").styles(MELEE).prayer("Protect from Melee").dragonfire()
			.loc(CATACOMBS, BRIMHAVEN)));
		add(dragon(t("Steel dragons").styles(MELEE).prayer("Protect from Melee").dragonfire()
			.loc(CATACOMBS, BRIMHAVEN)));
		add(dragon(t("Mithril dragons").styles(MELEE, RANGED).prayer("Protect from Magic").dragonfire()
			.loc(ANCIENT_CAVERN)));
		add(dragon(t("Rune dragons").styles(RANGED, MELEE).prayer("Protect from Magic").dragonfire()
			.requireAll(Slot.FEET, "Insulated boots tegen hun bliksem", Gear.of("Insulated boots"))
			.loc(LITHKREN)));
		add(dragon(t("Red dragons").alias("Red dragon", "Brutal red dragons").styles(MELEE, RANGED)
			.prayer("Protect from Melee").dragonfire()
			.loc(BRIMHAVEN, CATACOMBS.note("Brutal red dragons: ranged of magic."))));
		add(dragon(t("Green dragons").styles(MELEE, RANGED).prayer("Protect from Melee").dragonfire()
			.loc(Location.of("Wilderness / Myths' Guild").note("Let op: wilderness is gevaarlijk."))));

		add(t("Cave horrors").alias("Cave horror").styles(MELEE).prayer("Protect from Melee")
			.requireAll(Slot.NECK, "Witchwood icon tegen hun gil", Gear.of("Witchwood icon"))
			.loc(MOS_LE_HARMLESS)
			.tip("Neem een light source mee: de grot is donker."));

		add(t("Cave kraken").alias("Kraken").styles(MAGIC).prayer(null).noPrayerPots()
			.loc(KRAKEN_COVE)
			.tip("Alleen magic werkt. Gebruik een trident of je beste autocast."));

		add(t("Cockatrice").styles(MELEE).prayer(null).noPrayerPots()
			.requireAll(Slot.SHIELD, "Mirror shield tegen hun blik", Gear.of("V's shield"), Gear.of("Mirror shield"))
			.loc(FREM));

		add(t("Dagannoth").styles(MELEE, RANGED).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, geen cannon."), LIGHTHOUSE, WATERBIRTH));

		add(t("Dark beasts").alias("Dark beast").styles(RANGED, MELEE).prayer("Protect from Melee")
			.loc(MOURNER_TUNNELS, IORWERTH));

		add(dragon(t("Drakes").alias("Drake").styles(RANGED, MELEE).prayer("Protect from Missiles")
			.requireAll(Slot.FEET, "Hete vloer in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM)
			.tip("Loop weg bij hun drakenvuur-special (lichtgevende vlekken).")));

		add(t("Dust devils").alias("Dust devil").styles(MELEE).prayer("Protect from Melee")
			.requireAll(Slot.HEAD, "Facemask tegen het stof", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Facemask"))
			.loc(CATACOMBS.note("Multi, erg snel met een multi-wapen of burst/barrage."), SMOKE_DUNGEON));

		add(t("Elves").alias("Elf").styles(MELEE).prayer("Protect from Melee")
			.loc(Location.of("Lletya / Iorwerth Camp").tele("Teleport crystal.", "re:Teleport crystal \\(\\d\\)"), IORWERTH));

		add(t("Fire giants").alias("Fire giant").styles(MELEE).prayer("Protect from Melee").weakToElement("Water")
			.loc(CATACOMBS, KARUULM.note("Boots of stone (of brimstone/granite) verplicht."), STRONGHOLD_CAVE,
				WATERFALL, BRIMHAVEN));

		add(t("Fossil Island wyverns").alias("Fossil island wyvern", "Wyverns").styles(RANGED, MELEE)
			.prayer("Protect from Missiles")
			.requireAll(Slot.SHIELD, "Schild tegen de ijsadem", Gear.of("Ancient wyvern shield"), Gear.of("Dragonfire ward"),
				Gear.of("Dragonfire shield"), Gear.of("Elemental shield"), Gear.of("Mind shield"))
			.loc(WYVERN_CAVE));

		add(t("Gargoyles").alias("Gargoyle").styles(MELEE).prayer("Protect from Melee")
			.needs("Rock hammer", "om ze af te maken (of zet Gargoyle smasher aan)", "Rock hammer", "Rock thrownhammer", "Granite hammer")
			.weakTo(CRUSH)
			.loc(SLAYER_TOWER.note("Bovenste verdieping.")));

		add(demon(t("Greater demons").alias("Greater demon").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, geen cannon."), CHASM, BRIMHAVEN)));

		add(t("Hellhounds").alias("Hellhound").styles(MELEE).prayer("Protect from Melee")
			.loc(STRONGHOLD_CAVE.note("Populair met cannon."), CATACOMBS, TAVERLEY));

		add(t("Hydras").alias("Hydra", "Alchemical Hydra").styles(RANGED).prayer("Protect from Missiles")
			.poison()
			.requireAll(Slot.FEET, "Hete vloer in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM)
			.tip("Hydras wisselen tussen ranged en magic; let op je prayer."));

		add(t("Jellies").alias("Jelly", "Warped jellies").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Warped jellies, multi."), FREM));

		add(t("Kalphite").alias("Kalphites").styles(MELEE).prayer("Protect from Melee")
			.prefer(MELEE, Slot.WEAPON, Gear.of("Keris partisan", "keris partisan.*").types(STAB, CRUSH, SLASH))
			.loc(KALPHITE_LAIR.note("Workers en soldiers, populair met cannon."), KALPHITE_CAVE)
			.tip("Keris partisan doet veel extra schade tegen kalphites."));

		add(t("Killerwatts").alias("Killerwatt").styles(MELEE).prayer(null).noPrayerPots()
			.requireAll(Slot.FEET, "Insulated boots tegen de bliksem", Gear.of("Insulated boots"))
			.loc(KILLERWATT_PLANE));

		add(t("Kurask").styles(MELEE, RANGED, MAGIC).prayer("Protect from Melee")
			.require(MELEE, Slot.WEAPON, "Alleen leaf-bladed wapens raken ze",
				Gear.of("Leaf-bladed battleaxe").types(SLASH, CRUSH), Gear.of("Leaf-bladed sword").types(STAB, SLASH),
				Gear.of("Leaf-bladed spear").twoHanded().types(STAB, SLASH, CRUSH))
			.require(RANGED, Slot.AMMO, "Alleen broad ammo raakt ze",
				Gear.of("Amethyst broad bolts"), Gear.of("Broad bolts"), Gear.of("Broad arrows"))
			.require(MAGIC, Slot.WEAPON, "Alleen Magic Dart werkt",
				Gear.of("Slayer's staff (e)").twoHanded().note("autocast Magic Dart"),
				Gear.of("Slayer's staff").twoHanded().note("autocast Magic Dart"))
			.loc(FREM, IORWERTH));

		add(t("Turoth").styles(MELEE, RANGED, MAGIC).prayer("Protect from Melee")
			.require(MELEE, Slot.WEAPON, "Alleen leaf-bladed wapens raken ze",
				Gear.of("Leaf-bladed battleaxe").types(SLASH, CRUSH), Gear.of("Leaf-bladed sword").types(STAB, SLASH),
				Gear.of("Leaf-bladed spear").twoHanded().types(STAB, SLASH, CRUSH))
			.require(RANGED, Slot.AMMO, "Alleen broad ammo raakt ze",
				Gear.of("Amethyst broad bolts"), Gear.of("Broad bolts"), Gear.of("Broad arrows"))
			.require(MAGIC, Slot.WEAPON, "Alleen Magic Dart werkt",
				Gear.of("Slayer's staff (e)").twoHanded().note("autocast Magic Dart"),
				Gear.of("Slayer's staff").twoHanded().note("autocast Magic Dart"))
			.loc(FREM));

		add(demon(t("Lesser demons").alias("Lesser demon").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS, CHASM, Location.of("Karamja Volcano").tele("Amulet of glory (Karamja).", GLORY))));

		add(t("Lizardmen").alias("Lizardman", "Lizardman shamans").styles(RANGED).prayer("Protect from Missiles")
			.poison()
			.loc(LIZARD_CANYON, LIZARD_CAVES)
			.tip("Shamans: weg van hun spring-aanval en de kleine spawns."));

		add(t("Mutated zygomites").alias("Zygomites", "Zygomite").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Fungicide spray", "om ze af te maken", "re:Fungicide spray \\d+")
			.loc(ZANARIS, Location.of("Fossil Island (Ancient zygomites)").tele("Digsite pendant.", DIGSITE)));

		add(t("Nechryael").alias("Greater nechryael").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Greater nechryael, multi. Erg goed met burst/barrage."), SLAYER_TOWER, IORWERTH));

		add(t("Skeletal wyverns").alias("Skeletal wyvern").styles(MELEE, RANGED).prayer("Protect from Missiles")
			.requireAll(Slot.SHIELD, "Schild tegen de ijsadem", Gear.of("Ancient wyvern shield"), Gear.of("Dragonfire ward"),
				Gear.of("Dragonfire shield"), Gear.of("Elemental shield"), Gear.of("Mind shield"))
			.weakTo(CRUSH)
			.loc(ASGARNIAN_ICE));

		add(t("Smoke devils").alias("Smoke devil").styles(RANGED, MELEE).prayer("Protect from Missiles")
			.requireAll(Slot.HEAD, "Facemask tegen de rook", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Facemask"))
			.loc(SMOKE_DEVIL_DUNGEON));

		add(t("Spiritual creatures").alias("Spiritual mages", "Spiritual warriors", "Spiritual rangers")
			.styles(MELEE).prayer("Protect from Magic")
			.loc(GWD));

		add(t("Suqahs").alias("Suqah").styles(MAGIC, MELEE).prayer("Protect from Magic")
			.loc(LUNAR_ISLE));

		add(t("Trolls").alias("Troll").styles(MELEE).prayer("Protect from Missiles")
			.loc(DEATH_PLATEAU, Location.of("Troll Stronghold / Weiss").tele("Trollheim-teleport.", "Trollheim teleport")));

		add(t("TzHaar").styles(MELEE).prayer("Protect from Melee")
			.loc(MOR_UL_REK)
			.tip("Je kunt Tzhaar-Mej-Jal vragen om de Fight Caves (of Inferno) als task te doen."));

		add(t("Waterfiends").alias("Waterfiend").styles(RANGED, MELEE).prayer("Protect from Missiles")
			.loc(ANCIENT_CAVERN, KRAKEN_COVE));

		add(dragon(t("Wyrms").alias("Wyrm").styles(MELEE, RANGED).prayer("Protect from Magic")
			.requireAll(Slot.FEET, "Hete vloer in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM)));

		add(t("Sulphur lizards").styles(MELEE, RANGED).prayer("Protect from Melee")
			.requireAll(Slot.FEET, "Hete vloer in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM));

		// ---------------------------------------------------------------- middel / laag
		add(t("Cave crawlers").styles(MELEE).prayer(null).noPrayerPots().poison().loc(FREM));
		add(t("Rockslugs").alias("Rockslug").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Bag of salt", "om ze af te maken (of zet Slug salter aan)", "Bag of salt")
			.loc(FREM));
		add(t("Desert lizards").alias("Lizards", "Desert lizard").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Ice cooler", "om ze af te maken (of zet Reptile freezer aan)", "Ice cooler")
			.bring("Waterskins", 4, "tegen de woestijnhitte", "re:Waterskin\\([1-4]\\)")
			.loc(DESERT));
		add(t("Harpie bug swarms").alias("Harpie bug swarm").styles(MELEE).prayer(null).noPrayerPots()
			.requireAll(Slot.SHIELD, "Lit bug lantern nodig", Gear.of("Lit bug lantern"))
			.loc(Location.of("Karamja (ten zuiden van Brimhaven)").tele("Amulet of glory (Karamja).", GLORY)));
		add(t("Molanisks").alias("Molanisk").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Slayer bell", "om ze uit de muur te lokken", "Slayer bell")
			.loc(Location.of("Dorgeshuun mines (Dorgesh-Kaan)")));
		add(t("Pyrefiends").alias("Pyrefiend").styles(MELEE).prayer(null).noPrayerPots().loc(FREM));
		add(t("Infernal mages").styles(MELEE).prayer("Protect from Magic").loc(SLAYER_TOWER));
		add(undead(t("Crawling hands").alias("Crawling hand").styles(MELEE).prayer(null).noPrayerPots().loc(SLAYER_TOWER)));
		add(undead(t("Shades").alias("Shade").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS, Location.of("Mort'ton (Shade Catacombs)").tele("Mort'ton-teleport.", "Mort'ton teleport"))));
		add(undead(t("Ghosts").alias("Ghost").styles(MELEE).prayer(null)
			.loc(CATACOMBS, TAVERLEY)));
		add(undead(t("Skeletons").alias("Skeleton").styles(MELEE).prayer(null).weakTo(CRUSH)
			.loc(CATACOMBS, Location.of("Edgeville Dungeon").cannon())));
		add(t("Hill giants").alias("Hill giant").styles(MELEE).prayer(null).noPrayerPots()
			.loc(CATACOMBS, Location.of("Edgeville Dungeon").cannon()));
		add(t("Moss giants").alias("Moss giant").styles(MELEE).prayer(null).noPrayerPots()
			.loc(CATACOMBS, Location.of("Varrock Sewers").tele("Varrock-teleport.", "Varrock teleport")));
		add(t("Ice giants").alias("Ice giant").styles(MELEE).prayer(null).noPrayerPots().weakToElement("Fire").loc(ASGARNIAN_ICE));
		add(t("Ogres").alias("Ogre").styles(RANGED, MELEE).prayer(null).noPrayerPots()
			.loc(Location.of("Combat Training Camp (Ardougne)").cannon()));
		add(t("Cyclopes").alias("Cyclops").styles(MELEE).prayer(null).noPrayerPots()
			.loc(Location.of("Warriors' Guild (bovenste verdieping)").note("Goed voor defenders.")));
		add(t("Bats").styles(MELEE).prayer(null).noPrayerPots().food(4));

		add(t("Bosses").styles(MELEE).prayer(null)
			.tip("Kies je boss bij de slayer master. Gear hangt sterk af van de boss: zie de OSRS Wiki-strategiepagina."));
	}

	// ------------------------------------------------------------------ zwaktes

	/** Demonbane (Arclight/Emberlight, Scorching bow). */
	private static TaskInfo demon(TaskInfo t)
	{
		return t.prefer(MELEE, Slot.WEAPON, Gear.of("Emberlight").types(SLASH, STAB), Gear.of("Arclight").types(SLASH, STAB))
			.prefer(RANGED, Slot.WEAPON, Gear.of("Scorching bow").twoHanded().ammo(Gear.Ammo.ARROWS).types(STANDARD))
			.tip("Demon: Arclight/Emberlight of Scorching bow doen extra schade.");
	}

	/** Dragonbane (Dragon hunter lance/crossbow). */
	private static TaskInfo dragon(TaskInfo t)
	{
		return t.prefer(MELEE, Slot.WEAPON, Gear.of("Dragon hunter lance").types(STAB, SLASH, CRUSH))
			.prefer(RANGED, Slot.WEAPON, Gear.of("Dragon hunter crossbow", "dragon hunter crossbow( \\((t|b)\\))?").ammo(Gear.Ammo.BOLTS).types(HEAVY));
	}

	/** Salve amulet tegen undead. */
	private static TaskInfo undead(TaskInfo t)
	{
		Gear ei = Gear.of("Salve amulet(ei)", "salve amulet ?\\(ei\\)");
		Gear i = Gear.of("Salve amulet(i)", "salve amulet ?\\(i\\)");
		return t.prefer(MELEE, Slot.NECK, ei, i, Gear.of("Salve amulet (e)", "salve amulet ?\\(e\\)"), Gear.of("Salve amulet"))
			.prefer(RANGED, Slot.NECK, ei, i)
			.prefer(MAGIC, Slot.NECK, ei, i)
			.tip("Undead: de salve amulet-bonus stapelt niet met je slayer helm (de salve telt).");
	}

	private static TaskInfo t(String name)
	{
		return new TaskInfo(name);
	}

	private static void add(TaskInfo t)
	{
		TASKS.add(t);
	}

	// ------------------------------------------------------------------ opzoeken

	public static List<TaskInfo> all()
	{
		return Collections.unmodifiableList(TASKS);
	}

	/** Zoekt de task op naam; null als we hem niet kennen. */
	public static TaskInfo find(String taskName)
	{
		if (taskName == null || taskName.trim().isEmpty())
		{
			return null;
		}
		for (TaskInfo t : TASKS)
		{
			if (t.matches(taskName))
			{
				return t;
			}
		}
		// "Black dragons" vs "black dragon": probeer zonder meervoud-s
		String n = TaskInfo.normalize(taskName);
		for (TaskInfo t : TASKS)
		{
			String tn = TaskInfo.normalize(t.getName());
			if (tn.equals(n + "s") || (tn + "s").equals(n))
			{
				return t;
			}
		}
		return null;
	}

	/** Een algemene task voor monsters waar we geen data van hebben. */
	public static TaskInfo generic(String taskName)
	{
		return new TaskInfo(taskName).styles(MELEE, RANGED, MAGIC)
			.tip("Voor deze task heb ik geen specifieke data. De gear hieronder is je beste algemene setup; kijk op de OSRS Wiki voor locaties.");
	}
}
