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
		.note("No cannon. Monsters that drop bones restore some prayer on kill, and you get ancient shards and dark totem pieces.")
		.tele("Kourend Castle teleport or Book of the dead; the entrance is at the statue in the middle of Great Kourend.",
			"Kourend castle teleport", "Book of the dead", XERIC);
	static final Location KARUULM = Location.of("Karuulm Slayer Dungeon").kourend()
		.note("Hot floor: boots of stone, granite boots or boots of brimstone required.")
		.tele("Rada's blessing 3/4 (Mount Karuulm) or fairy ring CIR.", "re:Rada's blessing [34]", DRAMEN, LUNAR);
	static final Location CHASM = Location.of("Chasm of Fire").kourend()
		.note("Demons in Great Kourend, no cannon.")
		.tele("Xeric's talisman or fairy ring; see the OSRS Wiki for the route.", XERIC, DRAMEN, LUNAR);
	static final Location SLAYER_TOWER = Location.of("Slayer Tower (Morytania)")
		.tele("Slayer ring (Slayer Tower) or fairy ring CKS.", SLAYER_RING, DRAMEN, LUNAR);
	static final Location STRONGHOLD_CAVE = Location.of("Stronghold Slayer Cave").cannon()
		.tele("Slayer ring (Stronghold Slayer Cave); the entrance is next to Nieve in the Gnome Stronghold.", SLAYER_RING, "Royal seed pod");
	static final Location TAVERLEY = Location.of("Taverley Dungeon").cannon()
		.tele("Falador teleport and walk to Taverley, or a house portal.", "Falador teleport", GAMES);
	static final Location BRIMHAVEN = Location.of("Brimhaven Dungeon")
		.note("Entry costs 875 coins (free with Karamja gloves 4).")
		.tele("Amulet of glory (Karamja) and walk, or fairy ring CKR.", GLORY, DRAMEN, LUNAR);
	static final Location FREM = Location.of("Fremennik Slayer Dungeon")
		.tele("Fairy ring AJR, or Rellekka (enchanted lyre).", DRAMEN, LUNAR, "re:Enchanted lyre\\(\\d\\)");
	static final Location KALPHITE_LAIR = Location.of("Kalphite Lair").cannon()
		.note("You need a rope the first time to climb down.")
		.tele("Fairy ring BIQ (Kalphite Lair).", DRAMEN, LUNAR);
	static final Location KALPHITE_CAVE = Location.of("Kalphite Cave (Desert)").cannon()
		.tele("Desert amulet / Nardah and walk; see the wiki.", "re:Desert amulet [2-4]");
	static final Location LIGHTHOUSE = Location.of("Lighthouse (dagannoth)").cannon()
		.note("Requires Horror from the Deep.")
		.tele("Fairy ring ALP and walk.", DRAMEN, LUNAR);
	static final Location WATERBIRTH = Location.of("Waterbirth Island Dungeon").multi()
		.note("Solo? Bring a pet rock and a thrown axe for the doors.")
		.tele("Boat from Rellekka (enchanted lyre / fairy ring AJR).", "re:Enchanted lyre\\(\\d\\)", DRAMEN, LUNAR);
	static final Location SMOKE_DUNGEON = Location.of("Smoke Dungeon (Pollnivneach)").cannon()
		.note("Facemask or slayer helmet required.")
		.tele("Pollnivneach teleport (tablet/house portal).", "Pollnivneach teleport");
	static final Location SMOKE_DEVIL_DUNGEON = Location.of("Smoke Devil Dungeon").cannon().multi()
		.note("Facemask or slayer helmet required. Great with a cannon.")
		.tele("Fairy ring BKP (near Castle Wars) and walk.", DRAMEN, LUNAR);
	static final Location GWD = Location.of("God Wars Dungeon").multi()
		.note("70 Strength, Agility or Ranged needed depending on the room; wear god items against aggression.")
		.tele("Trollheim teleport or Ghommal's hilt (God Wars).", "Trollheim teleport", "re:Ghommal's hilt [2-6]");
	static final Location ASGARNIAN_ICE = Location.of("Asgarnian Ice Dungeon (wyvern area)")
		.tele("Fairy ring AIQ (Mudskipper Point) and walk.", DRAMEN, LUNAR);
	static final Location WYVERN_CAVE = Location.of("Fossil Island Wyvern Cave")
		.note("Requires Bone Voyage.")
		.tele("Digsite pendant (Fossil Island) or a mushtree.", DIGSITE);
	static final Location LITHKREN = Location.of("Lithkren Vault")
		.note("Requires Dragon Slayer II.")
		.tele("Digsite pendant (Lithkren).", DIGSITE);
	static final Location ANCIENT_CAVERN = Location.of("Ancient Cavern")
		.note("Requires Barbarian Firemaking training (whirlpool at Baxtorian Falls).")
		.tele("Games necklace (Barbarian Outpost) and jump into the whirlpool.", GAMES);
	static final Location KRAKEN_COVE = Location.of("Kraken Cove")
		.tele("Fairy ring AKQ (Piscatoris) and walk north.", DRAMEN, LUNAR);
	static final Location MOS_LE_HARMLESS = Location.of("Mos Le'Harmless Cave")
		.note("Requires Cabin Fever.")
		.tele("Mos Le'Harmless teleport (tablet) or Ectophial + boat.", "Mos le'harmless teleport", "Ectophial");
	static final Location ZANARIS = Location.of("Zanaris")
		.tele("Enter Zanaris through the shed in Lumbridge Swamp or a fairy ring (Dramen or Lunar staff).", DRAMEN, LUNAR);
	static final Location LIZARD_CANYON = Location.of("Lizardman Canyon / Settlement").kourend()
		.tele("Xeric's talisman or fairy ring; see the wiki.", XERIC, DRAMEN, LUNAR);
	static final Location LIZARD_CAVES = Location.of("Lizardman Caves (shamans)").kourend()
		.note("Shamans: move away from the spawns; the acid poisons you.")
		.tele("Xeric's talisman (Xeric's Glade) and walk.", XERIC);
	static final Location DEATH_PLATEAU = Location.of("Death Plateau").cannon()
		.tele("Games necklace (Burthorpe) and walk up, or Trollheim teleport.", GAMES, "Trollheim teleport");
	static final Location STRONGHOLD_SECURITY = Location.of("Stronghold of Security")
		.note("Ankou are on the 4th floor.")
		.tele("Walk from Barbarian Village (Edgeville / Varrock).", "Varrock teleport");
	static final Location MOURNER_TUNNELS = Location.of("Mourner Tunnels")
		.note("Requires Mourning's End Part II.")
		.tele("Ardougne teleport / Ardougne cloak and walk.", "Ardougne teleport", "re:Ardougne cloak [1-4]");
	static final Location IORWERTH = Location.of("Iorwerth Dungeon (Prifddinas)")
		.note("Requires Song of the Elves.")
		.tele("Teleport crystal (Prifddinas).", "re:Teleport crystal \\(\\d\\)", "Eternal teleport crystal");
	static final Location WATERFALL = Location.of("Waterfall Dungeon")
		.note("Requires the Waterfall Quest.")
		.tele("Games necklace (Barbarian Outpost) and walk.", GAMES);
	static final Location LUNAR_ISLE = Location.of("Lunar Isle")
		.note("Requires Lunar Diplomacy; seal of passage or Moonclan outfit (until Dream Mentor).")
		.tele("Lunar spellbook (Moonclan teleport) or a house portal.");
	static final Location MOR_UL_REK = Location.of("Mor Ul Rek (TzHaar)")
		.note("Fire cape needed for Mor Ul Rek; you can also do the Fight Caves as your task.")
		.tele("Karamja gloves / fairy ring BLP.", DRAMEN, LUNAR);
	static final Location KILLERWATT_PLANE = Location.of("Killerwatt Plane")
		.note("Requires Ernest the Chicken; via Draynor Manor.")
		.tele("Amulet of glory (Draynor Village) and walk.", GLORY);
	static final Location BRINE_CAVERN = Location.of("Brine Rat Cavern")
		.note("Requires Olaf's Quest; dig with a spade at the rocks.")
		.tele("Fairy ring AJR / Rellekka and walk south.", DRAMEN, LUNAR);
	static final Location JORMUNGAND = Location.of("Jormungand's Prison")
		.note("Requires The Fremennik Exiles; basilisk knights need the slayer unlock.")
		.tele("Enchanted lyre / boat to the island.", "re:Enchanted lyre\\(\\d\\)");
	static final Location DESERT = Location.of("Kharidian Desert (near Nardah)")
		.tele("Desert amulet / Nardah teleport and walk.", "re:Desert amulet [2-4]");
	static final Location EVIL_CHICKEN = Location.of("Evil Chicken's Lair (Zanaris)")
		.tele("In Zanaris, put a raw chicken on the shrine.", DRAMEN, LUNAR);

	private static final List<TaskInfo> TASKS = new ArrayList<>();

	static
	{
		// ---------------------------------------------------------------- hoge tasks
		add(t("Aberrant spectres").alias("Aberrant spectre", "Deviant spectres").styles(MELEE, RANGED, MAGIC)
			.prayer("Protect from Magic")
			.requireAll(Slot.HEAD, "Nose peg against their stench", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Nose peg"))
			.loc(CATACOMBS.note("Deviant spectres (60 Slayer), multi. No cannon."),
				STRONGHOLD_CAVE, SLAYER_TOWER));

		add(demon(t("Abyssal demons").alias("Abyssal demon").styles(MELEE)
			.prayer("Protect from Melee")
			.loc(CATACOMBS.note("Best spot: multi, lots of abyssal demons, prayer back from the ashes. No cannon."),
				SLAYER_TOWER)
			.tip("A whip or tentacle is fine; demonbane (Arclight/Emberlight) deals extra damage.")));

		add(dragon(t("Adamant dragons").styles(RANGED, MELEE)
			.prayer("Protect from Magic")
			.dragonfire().poison()
			.loc(LITHKREN)
			.tip("Dragon hunter weapons are much stronger here. Ruby bolts (e) work well.")));

		add(undead(t("Ankou").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, no cannon."), STRONGHOLD_SECURITY)));

		add(t("Aviansie").alias("Aviansies").styles(RANGED).prayer("Protect from Missiles")
			.loc(GWD.note("Armadyl and Bandos areas; 70 Agility or 70 Strength."))
			.tip("They fly: only ranged or magic can hit them."));

		add(t("Banshees").alias("Banshee", "Twisted banshees").styles(MELEE).prayer("Protect from Magic")
			.requireAll(Slot.HEAD, "Earmuffs against their scream", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Earmuffs"))
			.loc(CATACOMBS.note("Twisted banshees, multi."), SLAYER_TOWER.note("Ground floor.")));

		add(t("Basilisks").alias("Basilisk", "Basilisk knights").styles(MELEE).prayer("Protect from Melee")
			.requireAll(Slot.SHIELD, "Mirror shield against their gaze", Gear.of("V's shield"), Gear.of("Mirror shield"))
			.loc(FREM, JORMUNGAND));

		add(demon(t("Black demons").alias("Black demon").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, no cannon."), TAVERLEY, CHASM, BRIMHAVEN)));

		add(dragon(t("Black dragons").alias("Black dragon", "Brutal black dragons").styles(MELEE, RANGED)
			.prayer("Protect from Melee").dragonfire()
			.loc(TAVERLEY.note("Baby black dragons count too."), CATACOMBS.note("Brutal black dragons (77 Slayer): use ranged or magic."),
				EVIL_CHICKEN)));

		add(t("Bloodveld").alias("Bloodvelds", "Mutated bloodveld").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Mutated bloodveld, multi."), STRONGHOLD_CAVE, SLAYER_TOWER, GWD.note("Mutated bloodveld in the Zamorak area.")));

		add(dragon(t("Blue dragons").alias("Blue dragon", "Brutal blue dragons").styles(MELEE, RANGED)
			.prayer("Protect from Melee").dragonfire()
			.loc(TAVERLEY, CATACOMBS.note("Brutal blue dragons: use ranged or magic."))));

		add(t("Brine rats").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Spade", "to dig into the cave", "Spade")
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
			.requireAll(Slot.FEET, "Insulated boots against their lightning", Gear.of("Insulated boots"))
			.loc(LITHKREN)));
		add(dragon(t("Red dragons").alias("Red dragon", "Brutal red dragons").styles(MELEE, RANGED)
			.prayer("Protect from Melee").dragonfire()
			.loc(BRIMHAVEN, CATACOMBS.note("Brutal red dragons: use ranged or magic."))));
		add(dragon(t("Green dragons").styles(MELEE, RANGED).prayer("Protect from Melee").dragonfire()
			.loc(Location.of("Wilderness / Myths' Guild").note("Careful: the Wilderness is dangerous."))));

		add(t("Cave horrors").alias("Cave horror").styles(MELEE).prayer("Protect from Melee")
			.requireAll(Slot.NECK, "Witchwood icon against their scream", Gear.of("Witchwood icon"))
			.loc(MOS_LE_HARMLESS)
			.tip("Bring a light source: the cave is dark."));

		add(t("Cave kraken").alias("Kraken").styles(MAGIC).prayer(null).noPrayerPots()
			.loc(KRAKEN_COVE)
			.tip("Only magic works. Use a trident or your best autocast."));

		add(t("Cockatrice").styles(MELEE).prayer(null).noPrayerPots()
			.requireAll(Slot.SHIELD, "Mirror shield against their gaze", Gear.of("V's shield"), Gear.of("Mirror shield"))
			.loc(FREM));

		add(t("Dagannoth").styles(MELEE, RANGED).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, no cannon."), LIGHTHOUSE, WATERBIRTH));

		add(t("Dark beasts").alias("Dark beast").styles(RANGED, MELEE).prayer("Protect from Melee")
			.loc(MOURNER_TUNNELS, IORWERTH));

		add(dragon(t("Drakes").alias("Drake").styles(RANGED, MELEE).prayer("Protect from Missiles")
			.requireAll(Slot.FEET, "Hot floor in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM)
			.tip("Move away from their dragonfire special (glowing tiles).")));

		add(t("Dust devils").alias("Dust devil").styles(MELEE).prayer("Protect from Melee")
			.requireAll(Slot.HEAD, "Facemask against the dust", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Facemask"))
			.loc(CATACOMBS.note("Multi, very fast with a multi-target weapon or burst/barrage."), SMOKE_DUNGEON));

		add(t("Elves").alias("Elf").styles(MELEE).prayer("Protect from Melee")
			.loc(Location.of("Lletya / Iorwerth Camp").tele("Teleport crystal.", "re:Teleport crystal \\(\\d\\)"), IORWERTH));

		add(t("Fire giants").alias("Fire giant").styles(MELEE).prayer("Protect from Melee").weakToElement("Water")
			.loc(CATACOMBS, KARUULM.note("Boots of stone (or brimstone/granite) required."), STRONGHOLD_CAVE,
				WATERFALL, BRIMHAVEN));

		add(t("Fossil Island wyverns").alias("Fossil island wyvern", "Wyverns").styles(RANGED, MELEE)
			.prayer("Protect from Missiles")
			.requireAll(Slot.SHIELD, "Shield against the icy breath", Gear.of("Ancient wyvern shield"), Gear.of("Dragonfire ward"),
				Gear.of("Dragonfire shield"), Gear.of("Elemental shield"), Gear.of("Mind shield"))
			.loc(WYVERN_CAVE));

		add(t("Gargoyles").alias("Gargoyle").styles(MELEE).prayer("Protect from Melee")
			.needs("Rock hammer", "to finish them off (or unlock Gargoyle smasher)", "Rock hammer", "Rock thrownhammer", "Granite hammer")
			.weakTo(CRUSH)
			.loc(SLAYER_TOWER.note("Top floor.")));

		add(demon(t("Greater demons").alias("Greater demon").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Multi, no cannon."), CHASM, BRIMHAVEN)));

		add(t("Hellhounds").alias("Hellhound").styles(MELEE).prayer("Protect from Melee")
			.loc(STRONGHOLD_CAVE.note("Popular with a cannon."), CATACOMBS, TAVERLEY));

		add(t("Hydras").alias("Hydra", "Alchemical Hydra").styles(RANGED).prayer("Protect from Missiles")
			.poison()
			.requireAll(Slot.FEET, "Hot floor in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM)
			.tip("Hydras switch between ranged and magic; watch your prayer."));

		add(t("Jellies").alias("Jelly", "Warped jellies").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Warped jellies, multi."), FREM));

		add(t("Kalphite").alias("Kalphites").styles(MELEE).prayer("Protect from Melee")
			.prefer(MELEE, Slot.WEAPON, Gear.of("Keris partisan", "keris partisan.*").types(STAB, CRUSH, SLASH))
			.loc(KALPHITE_LAIR.note("Workers and soldiers, popular with a cannon."), KALPHITE_CAVE)
			.tip("Keris partisan deals a lot of extra damage to kalphites."));

		add(t("Killerwatts").alias("Killerwatt").styles(MELEE).prayer(null).noPrayerPots()
			.requireAll(Slot.FEET, "Insulated boots against the lightning", Gear.of("Insulated boots"))
			.loc(KILLERWATT_PLANE));

		add(t("Kurask").styles(MELEE, RANGED, MAGIC).prayer("Protect from Melee")
			.require(MELEE, Slot.WEAPON, "Only leaf-bladed weapons can hit them",
				Gear.of("Leaf-bladed battleaxe").types(SLASH, CRUSH), Gear.of("Leaf-bladed sword").types(STAB, SLASH),
				Gear.of("Leaf-bladed spear").twoHanded().types(STAB, SLASH, CRUSH))
			.require(RANGED, Slot.AMMO, "Only broad ammo can hit them",
				Gear.of("Amethyst broad bolts"), Gear.of("Broad bolts"), Gear.of("Broad arrows"))
			.require(MAGIC, Slot.WEAPON, "Only Magic Dart works",
				Gear.of("Slayer's staff (e)").twoHanded().note("autocast Magic Dart"),
				Gear.of("Slayer's staff").twoHanded().note("autocast Magic Dart"))
			.loc(FREM, IORWERTH));

		add(t("Turoth").styles(MELEE, RANGED, MAGIC).prayer("Protect from Melee")
			.require(MELEE, Slot.WEAPON, "Only leaf-bladed weapons can hit them",
				Gear.of("Leaf-bladed battleaxe").types(SLASH, CRUSH), Gear.of("Leaf-bladed sword").types(STAB, SLASH),
				Gear.of("Leaf-bladed spear").twoHanded().types(STAB, SLASH, CRUSH))
			.require(RANGED, Slot.AMMO, "Only broad ammo can hit them",
				Gear.of("Amethyst broad bolts"), Gear.of("Broad bolts"), Gear.of("Broad arrows"))
			.require(MAGIC, Slot.WEAPON, "Only Magic Dart works",
				Gear.of("Slayer's staff (e)").twoHanded().note("autocast Magic Dart"),
				Gear.of("Slayer's staff").twoHanded().note("autocast Magic Dart"))
			.loc(FREM));

		add(demon(t("Lesser demons").alias("Lesser demon").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS, CHASM, Location.of("Karamja Volcano").tele("Amulet of glory (Karamja).", GLORY))));

		add(t("Lizardmen").alias("Lizardman", "Lizardman shamans").styles(RANGED).prayer("Protect from Missiles")
			.poison()
			.loc(LIZARD_CANYON, LIZARD_CAVES)
			.tip("Shamans: move away from their jump attack and the small spawns."));

		add(t("Mutated zygomites").alias("Zygomites", "Zygomite").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Fungicide spray", "to finish them off", "re:Fungicide spray \\d+")
			.loc(ZANARIS, Location.of("Fossil Island (Ancient zygomites)").tele("Digsite pendant.", DIGSITE)));

		add(t("Nechryael").alias("Greater nechryael").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS.note("Greater nechryael, multi. Great for burst/barrage."), SLAYER_TOWER, IORWERTH));

		add(t("Skeletal wyverns").alias("Skeletal wyvern").styles(MELEE, RANGED).prayer("Protect from Missiles")
			.requireAll(Slot.SHIELD, "Shield against the icy breath", Gear.of("Ancient wyvern shield"), Gear.of("Dragonfire ward"),
				Gear.of("Dragonfire shield"), Gear.of("Elemental shield"), Gear.of("Mind shield"))
			.weakTo(CRUSH)
			.loc(ASGARNIAN_ICE));

		add(t("Smoke devils").alias("Smoke devil").styles(RANGED, MELEE).prayer("Protect from Missiles")
			.requireAll(Slot.HEAD, "Facemask against the smoke", GearData.SLAYER_HELM_I, GearData.SLAYER_HELM, Gear.of("Facemask"))
			.loc(SMOKE_DEVIL_DUNGEON));

		add(t("Spiritual creatures").alias("Spiritual mages", "Spiritual warriors", "Spiritual rangers")
			.styles(MELEE).prayer("Protect from Magic")
			.loc(GWD));

		add(t("Suqahs").alias("Suqah").styles(MAGIC, MELEE).prayer("Protect from Magic")
			.loc(LUNAR_ISLE));

		add(t("Trolls").alias("Troll").styles(MELEE).prayer("Protect from Missiles")
			.loc(DEATH_PLATEAU, Location.of("Troll Stronghold / Weiss").tele("Trollheim teleport.", "Trollheim teleport")));

		add(t("TzHaar").styles(MELEE).prayer("Protect from Melee")
			.loc(MOR_UL_REK)
			.tip("You can ask TzHaar-Mej-Jal to do the Fight Caves (or Inferno) as your task."));

		add(t("Waterfiends").alias("Waterfiend").styles(RANGED, MELEE).prayer("Protect from Missiles")
			.loc(ANCIENT_CAVERN, KRAKEN_COVE));

		add(dragon(t("Wyrms").alias("Wyrm").styles(MELEE, RANGED).prayer("Protect from Magic")
			.requireAll(Slot.FEET, "Hot floor in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM)));

		add(t("Sulphur lizards").styles(MELEE, RANGED).prayer("Protect from Melee")
			.requireAll(Slot.FEET, "Hot floor in Karuulm", Gear.of("Boots of brimstone"), Gear.of("Granite boots"), Gear.of("Boots of stone"))
			.loc(KARUULM));

		// ---------------------------------------------------------------- middel / laag
		add(t("Cave crawlers").styles(MELEE).prayer(null).noPrayerPots().poison().loc(FREM));
		add(t("Rockslugs").alias("Rockslug").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Bag of salt", "to finish them off (or unlock Slug salter)", "Bag of salt")
			.loc(FREM));
		add(t("Desert lizards").alias("Lizards", "Desert lizard").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Ice cooler", "to finish them off (or unlock Reptile freezer)", "Ice cooler")
			.bring("Waterskins", 4, "against the desert heat", "re:Waterskin\\([1-4]\\)")
			.loc(DESERT));
		add(t("Harpie bug swarms").alias("Harpie bug swarm").styles(MELEE).prayer(null).noPrayerPots()
			.requireAll(Slot.SHIELD, "Lit bug lantern required", Gear.of("Lit bug lantern"))
			.loc(Location.of("Karamja (south of Brimhaven)").tele("Amulet of glory (Karamja).", GLORY)));
		add(t("Molanisks").alias("Molanisk").styles(MELEE).prayer(null).noPrayerPots()
			.needs("Slayer bell", "to lure them out of the wall", "Slayer bell")
			.loc(Location.of("Dorgeshuun mines (Dorgesh-Kaan)")));
		add(t("Pyrefiends").alias("Pyrefiend").styles(MELEE).prayer(null).noPrayerPots().loc(FREM));
		add(t("Infernal mages").styles(MELEE).prayer("Protect from Magic").loc(SLAYER_TOWER));
		add(undead(t("Crawling hands").alias("Crawling hand").styles(MELEE).prayer(null).noPrayerPots().loc(SLAYER_TOWER)));
		add(undead(t("Shades").alias("Shade").styles(MELEE).prayer("Protect from Melee")
			.loc(CATACOMBS, Location.of("Mort'ton (Shade Catacombs)").tele("Mort'ton teleport.", "Mort'ton teleport"))));
		add(undead(t("Ghosts").alias("Ghost").styles(MELEE).prayer(null)
			.loc(CATACOMBS, TAVERLEY)));
		add(undead(t("Skeletons").alias("Skeleton").styles(MELEE).prayer(null).weakTo(CRUSH)
			.loc(CATACOMBS, Location.of("Edgeville Dungeon").cannon())));
		add(t("Hill giants").alias("Hill giant").styles(MELEE).prayer(null).noPrayerPots()
			.loc(CATACOMBS, Location.of("Edgeville Dungeon").cannon()));
		add(t("Moss giants").alias("Moss giant").styles(MELEE).prayer(null).noPrayerPots()
			.loc(CATACOMBS, Location.of("Varrock Sewers").tele("Varrock teleport.", "Varrock teleport")));
		add(t("Ice giants").alias("Ice giant").styles(MELEE).prayer(null).noPrayerPots().weakToElement("Fire").loc(ASGARNIAN_ICE));
		add(t("Ogres").alias("Ogre").styles(RANGED, MELEE).prayer(null).noPrayerPots()
			.loc(Location.of("Combat Training Camp (Ardougne)").cannon()));
		add(t("Cyclopes").alias("Cyclops").styles(MELEE).prayer(null).noPrayerPots()
			.loc(Location.of("Warriors' Guild (top floor)").note("Good for defenders.")));
		add(t("Bats").styles(MELEE).prayer(null).noPrayerPots().food(4));

		add(t("Bosses").styles(MELEE).prayer(null)
			.tip("Choose your boss at the slayer master. Gear depends heavily on the boss: see the OSRS Wiki strategy page."));
	}

	// ------------------------------------------------------------------ zwaktes

	/** Demonbane (Arclight/Emberlight, Scorching bow). */
	private static TaskInfo demon(TaskInfo t)
	{
		return t.prefer(MELEE, Slot.WEAPON, Gear.of("Emberlight").types(SLASH, STAB), Gear.of("Arclight").types(SLASH, STAB))
			.prefer(RANGED, Slot.WEAPON, Gear.of("Scorching bow").twoHanded().ammo(Gear.Ammo.ARROWS).types(STANDARD))
			.tip("Demon: Arclight/Emberlight or Scorching bow deal extra damage.");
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
			.tip("Undead: the salve amulet bonus does not stack with your slayer helmet (the salve counts).");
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
			.tip("No specific data for this task. The gear below is your best general setup; check the OSRS Wiki for locations.");
	}
}
