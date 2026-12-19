package com.slayerplanner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import static com.slayerplanner.AttackType.*;

/**
 * Algemene tier-lijsten per stijl en slot, beste eerst.
 * Taak-specifieke voorkeuren (slayer helm, demonbane, salve, dragonbane, ...) staan in TaskData.
 */
public final class GearData
{
	private GearData()
	{
	}

	// ---- Slayer helm / black mask: geldt voor alle stijlen (alleen de (i)-versie voor ranged/magic)
	static final Gear SLAYER_HELM_I = Gear.of("Slayer helmet (i)", ".*slayer helmet \\(i\\)");
	static final Gear SLAYER_HELM = Gear.of("Slayer helmet", ".*slayer helmet");
	static final Gear BLACK_MASK_I = Gear.of("Black mask (i)", "black mask \\(i\\)");
	static final Gear BLACK_MASK = Gear.of("Black mask", "black mask( \\(\\d+\\))?");

	private static final Map<Style, Map<Slot, List<Gear>>> TIERS = new EnumMap<>(Style.class);
	private static final Map<Gear.Ammo, List<Gear>> AMMO = new EnumMap<>(Gear.Ammo.class);

	static
	{
		// ---------------- MELEE
		Map<Slot, List<Gear>> m = new EnumMap<>(Slot.class);
		m.put(Slot.HEAD, list(SLAYER_HELM_I, SLAYER_HELM, BLACK_MASK_I, BLACK_MASK,
			g("Torva full helm"), g("Neitiznot faceguard"), g("Serpentine helm"), g("Inquisitor's great helm"),
			g("Helm of neitiznot"), g("Verac's helm"), g("Dragon med helm"), g("Rune full helm")));
		m.put(Slot.CAPE, list(Gear.of("Infernal max cape", "infernal max cape"), g("Infernal cape"),
			Gear.of("Fire max cape", "fire max cape"), g("Fire cape"), g("Mythical cape"), g("Obsidian cape"),
			Gear.of("Ardougne cloak", "ardougne cloak [1-4]"), g("Legends cape")));
		m.put(Slot.NECK, list(g("Amulet of rancour"), g("Amulet of torture"), g("Amulet of blood fury"),
			g("Amulet of fury"), Gear.of("Amulet of glory", "amulet of glory( ?\\(t?\\d\\)|\\(t\\))?"),
			g("Amulet of strength"), g("Amulet of power")));
		m.put(Slot.WEAPON, list(
			g("Scythe of vitur").twoHanded().types(SLASH, CRUSH),
			g("Soulreaper axe").twoHanded().types(SLASH, CRUSH),
			g("Osmumten's fang").types(STAB, SLASH),
			g("Ghrazi rapier").types(STAB, SLASH),
			g("Blade of saeldor").types(SLASH, STAB),
			g("Inquisitor's mace").types(CRUSH, STAB),
			g("Noxious halberd").twoHanded().types(SLASH, STAB),
			g("Abyssal tentacle").types(SLASH),
			g("Abyssal bludgeon").twoHanded().types(CRUSH),
			g("Abyssal whip").types(SLASH),
			g("Abyssal dagger").types(STAB, SLASH),
			g("Dragon scimitar").types(SLASH, STAB),
			g("Brine sabre").types(SLASH, STAB),
			g("Granite hammer").types(CRUSH),
			g("Dragon longsword").types(SLASH, STAB),
			g("Dragon warhammer").types(CRUSH),
			g("Rune scimitar").types(SLASH, STAB)));
		m.put(Slot.SHIELD, list(g("Avernic defender"), Gear.of("Dragon defender", "dragon defender( \\([tl]\\))?"),
			g("Rune defender"), g("Dragonfire shield"), g("Dragon sq shield"), g("Rune kiteshield")));
		m.put(Slot.AMMO, list(Gear.of("Rada's blessing", "rada's blessing [1-4]"),
			Gear.of("God blessing", "(holy|unholy|peaceful|honourable|war|ancient) blessing")));
		m.put(Slot.BODY, list(g("Torva platebody"), g("Bandos chestplate"), g("Inquisitor's hauberk"),
			g("Fighter torso"), g("Obsidian platebody"), g("Dragon chainbody"), g("Rune platebody")));
		m.put(Slot.LEGS, list(g("Torva platelegs"), g("Bandos tassets"), g("Inquisitor's plateskirt"),
			g("Obsidian platelegs"), g("Dragon platelegs"), g("Dragon plateskirt"), g("Rune platelegs")));
		m.put(Slot.HANDS, list(g("Ferocious gloves"), g("Barrows gloves"), g("Dragon gloves"), g("Rune gloves"),
			g("Combat bracelet"), g("Regen bracelet")));
		m.put(Slot.FEET, list(g("Avernic treads"), g("Primordial boots"), g("Dragon boots"), g("Guardian boots"),
			g("Bandos boots"), g("Climbing boots"), g("Rune boots")));
		m.put(Slot.RING, list(g("Ultor ring"), g("Berserker ring (i)"), g("Bellator ring"), g("Berserker ring"),
			g("Brimstone ring"), g("Warrior ring (i)"), g("Warrior ring")));
		TIERS.put(Style.MELEE, m);

		// ---------------- RANGED
		Map<Slot, List<Gear>> r = new EnumMap<>(Slot.class);
		r.put(Slot.HEAD, list(SLAYER_HELM_I, BLACK_MASK_I, g("Masori mask (f)"), g("Masori mask"),
			g("Armadyl helmet"), g("Crystal helm"), g("Karil's coif"), g("Archer helm"), g("Coif")));
		r.put(Slot.CAPE, list(Gear.of("Dizana's quiver", "(blessed )?dizana's quiver"),
			Gear.of("Ava's assembler", "(masori )?assembler max cape|ava's assembler"),
			g("Ava's accumulator"), g("Ava's attractor")));
		r.put(Slot.NECK, list(g("Necklace of anguish"), g("Amulet of fury"),
			Gear.of("Amulet of glory", "amulet of glory( ?\\(t?\\d\\)|\\(t\\))?"), g("Amulet of power")));
		r.put(Slot.WEAPON, list(
			g("Twisted bow").twoHanded().ammo(Gear.Ammo.ARROWS).types(STANDARD),
			Gear.of("Bow of faerdhinen", "bow of faerdhinen( \\(c\\))?").twoHanded().types(STANDARD),
			g("Zaryte crossbow").ammo(Gear.Ammo.BOLTS).types(HEAVY),
			g("Toxic blowpipe").twoHanded().note("don't forget scales and darts").types(LIGHT),
			g("Venator bow").twoHanded().ammo(Gear.Ammo.ARROWS).types(STANDARD),
			g("Armadyl crossbow").ammo(Gear.Ammo.BOLTS).types(HEAVY),
			g("Dragon crossbow").ammo(Gear.Ammo.BOLTS).types(HEAVY),
			g("Crystal bow").twoHanded().types(STANDARD),
			g("Rune crossbow").ammo(Gear.Ammo.BOLTS).types(HEAVY),
			g("Magic shortbow (i)").twoHanded().ammo(Gear.Ammo.MSB_ARROWS).types(STANDARD),
			g("Magic shortbow").twoHanded().ammo(Gear.Ammo.MSB_ARROWS).types(STANDARD)));
		r.put(Slot.SHIELD, list(g("Twisted buckler"), g("Dragonfire ward"), g("Odium ward"),
			Gear.of("Book of law", "book of law|holy book|unholy book|book of balance")));
		r.put(Slot.BODY, list(g("Masori body (f)"), g("Masori body"), g("Armadyl chestplate"), g("Crystal body"),
			g("Karil's leathertop"), g("Black d'hide body"), g("Red d'hide body"), g("Blue d'hide body"),
			g("Green d'hide body")));
		r.put(Slot.LEGS, list(g("Masori chaps (f)"), g("Masori chaps"), g("Armadyl chainskirt"), g("Crystal legs"),
			g("Karil's leatherskirt"), g("Black d'hide chaps"), g("Red d'hide chaps"), g("Blue d'hide chaps"),
			g("Green d'hide chaps")));
		r.put(Slot.HANDS, list(g("Zaryte vambraces"), g("Barrows gloves"), g("Black d'hide vambraces"),
			g("Red d'hide vambraces"), g("Combat bracelet")));
		r.put(Slot.FEET, list(g("Pegasian boots"), Gear.of("Blessed d'hide boots", ".*d'hide boots"),
			g("Ranger boots"), g("Snakeskin boots")));
		r.put(Slot.RING, list(g("Venator ring"), g("Archers ring (i)"), g("Archers ring"), g("Brimstone ring")));
		TIERS.put(Style.RANGED, r);

		// ---------------- MAGIC
		Map<Slot, List<Gear>> g = new EnumMap<>(Slot.class);
		g.put(Slot.HEAD, list(SLAYER_HELM_I, BLACK_MASK_I, g("Ancestral hat"), g("Virtus mask"),
			g("Ahrim's hood"), g("Infinity hat"), g("Mystic hat")));
		g.put(Slot.CAPE, list(Gear.of("Imbued god cape", "imbued (saradomin|guthix|zamorak) (max )?cape"),
			Gear.of("God cape", "(saradomin|guthix|zamorak) cape")));
		g.put(Slot.NECK, list(g("Occult necklace"), g("Amulet of fury"),
			Gear.of("Amulet of glory", "amulet of glory( ?\\(t?\\d\\)|\\(t\\))?"), g("Amulet of magic")));
		g.put(Slot.WEAPON, list(
			g("Tumeken's shadow").twoHanded(),
			Gear.of("Sanguinesti staff", "(holy )?sanguinesti staff"),
			Gear.of("Trident of the swamp", "trident of the swamp( \\(e\\))?"),
			g("Accursed sceptre"),
			Gear.of("Trident of the seas", "trident of the seas( \\(e\\))?"),
			g("Thammaron's sceptre"),
			g("Iban's staff (u)").twoHanded().note("autocast Iban Blast"),
			g("Slayer's staff (e)").twoHanded().note("autocast Magic Dart"),
			g("Slayer's staff").twoHanded().note("autocast Magic Dart"),
			Gear.of("Kodai wand", "kodai wand").note("autocast your best standard spell"),
			g("Master wand").note("autocast your best standard spell"),
			g("Staff of fire").twoHanded().note("autocast Fire Bolt/Blast/Wave/Surge")));
		g.put(Slot.SHIELD, list(g("Elidinis' ward (f)"), g("Elidinis' ward"), g("Arcane spirit shield"),
			g("Tome of fire"), g("Book of the dead"), g("Mage's book"), g("Malediction ward"), g("Unholy book")));
		g.put(Slot.BODY, list(g("Ancestral robe top"), g("Virtus robe top"), g("Ahrim's robetop"),
			g("Infinity top"), g("Mystic robe top")));
		g.put(Slot.LEGS, list(g("Ancestral robe bottom"), g("Virtus robe bottom"), g("Ahrim's robeskirt"),
			g("Infinity bottoms"), g("Mystic robe bottom")));
		g.put(Slot.HANDS, list(g("Confliction gauntlets"), g("Tormented bracelet"), g("Barrows gloves"),
			g("Infinity gloves"), g("Mystic gloves")));
		g.put(Slot.FEET, list(g("Eternal boots"), g("Infinity boots"), g("Mystic boots")));
		g.put(Slot.RING, list(g("Magus ring"), g("Seers ring (i)"), g("Seers ring"), g("Brimstone ring")));
		TIERS.put(Style.MAGIC, g);

		// ---------------- munitie per wapentype
		AMMO.put(Gear.Ammo.ARROWS, list(g("Dragon arrow"), g("Amethyst arrow"), g("Rune arrow"), g("Adamant arrow")));
		AMMO.put(Gear.Ammo.MSB_ARROWS, list(g("Amethyst arrow"), g("Rune arrow"), g("Adamant arrow")));
		AMMO.put(Gear.Ammo.BOLTS, list(g("Ruby dragon bolts (e)"), g("Diamond dragon bolts (e)"),
			g("Dragon bolts"), g("Ruby bolts (e)"), g("Diamond bolts (e)"), g("Runite bolts"), g("Broad bolts"),
			g("Adamant bolts")));
	}

	public static List<Gear> tiers(Style style, Slot slot)
	{
		List<Gear> l = TIERS.get(style).get(slot);
		return l == null ? Collections.emptyList() : l;
	}

	public static List<Gear> ammo(Gear.Ammo type)
	{
		List<Gear> l = AMMO.get(type);
		return l == null ? Collections.emptyList() : l;
	}

	static Gear g(String name)
	{
		return Gear.of(name);
	}

	static List<Gear> list(Gear... items)
	{
		return Collections.unmodifiableList(new ArrayList<>(Arrays.asList(items)));
	}
}
