package com.slayerplanner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Bepaalt gear, inventaris, locatie en aanvalstype voor een task op basis van wat je hebt. */
public final class Advisor
{
	/** Keuzes uit het paneel en de instellingen. */
	public static final class Options
	{
		/** null = automatisch kiezen. */
		public Style style;
		public boolean preferKourend;
		public boolean useCannon;
		public int food = 10;
		public int prayerPots = 4;
		/** Konar-locatie van je task, of null. */
		public String konarArea;
	}

	private static final List<Style> ALL_STYLES = Arrays.asList(Style.values());

	private static final String[] FOOD = {
		"Anglerfish", "Manta ray", "Dark crab", "Sea turtle", "Tuna potato", "Shark", "Cooked karambwan",
		"Monkfish", "Swordfish", "Lobster", "Bass", "Tuna", "Salmon", "Trout"};

	private static final List<Gear> ANTI_DRAGON_SHIELDS = Collections.unmodifiableList(Arrays.asList(
		Gear.of("Dragonfire shield"), Gear.of("Dragonfire ward"), Gear.of("Ancient wyvern shield"),
		Gear.of("Anti-dragon shield")));

	private static final ItemPattern SUPER_ANTIFIRE = ItemPattern.labeled("Super antifire",
		"(extended super antifire|super antifire potion)\\([1-4]\\)");

	private final TaskInfo task;
	private final OwnedItems owned;
	private final Options opt;
	private final boolean dragonShieldNeeded;

	private Advisor(TaskInfo task, OwnedItems owned, Options opt)
	{
		this.task = task;
		this.owned = owned;
		this.opt = opt;
		this.dragonShieldNeeded = task.isDragonfire() && owned.find(SUPER_ANTIFIRE) == null;
	}

	public static Advice advise(TaskInfo task, boolean known, OwnedItems owned, Options opt)
	{
		return new Advisor(task, owned, opt).build(known);
	}

	// ================================================================== hoofdlijn

	private Advice build(boolean known)
	{
		Advice a = new Advice();
		a.taskName = task.getName();
		a.known = known;
		a.konarArea = opt.konarArea;
		a.prayer = task.getPrayer();

		chooseStyle(a);
		chooseLocations(a);
		Chosen weapon = chooseGear(a);
		attackAdvice(a, weapon);
		chooseSupplies(a, weapon);

		a.tips.addAll(task.getTips());
		for (Advice.GearPick p : a.gear)
		{
			if (p.itemId > 0)
			{
				a.highlightIds.add(p.itemId);
			}
		}
		for (Advice.SupplyPick p : a.supplies)
		{
			if (p.itemId > 0)
			{
				a.highlightIds.add(p.itemId);
			}
		}
		return a;
	}

	/** Een gekozen item: de gear-regel plus wat je echt hebt. */
	private static final class Chosen
	{
		final Gear gear;
		final OwnedItems.Entry entry;

		Chosen(Gear gear, OwnedItems.Entry entry)
		{
			this.gear = gear;
			this.entry = entry;
		}
	}

	// ================================================================== stijl

	private void chooseStyle(Advice a)
	{
		List<Style> order = task.getStyles().isEmpty() ? ALL_STYLES : task.getStyles();
		if (opt.style != null)
		{
			a.style = opt.style;
			a.styleReason = "zelf gekozen";
			if (!order.contains(opt.style))
			{
				a.warnings.add(opt.style.getLabel() + " is voor deze task niet de gebruikelijke stijl.");
			}
			return;
		}
		Style withWeapon = null;
		for (Style s : order)
		{
			if (pickWeapon(s) == null)
			{
				continue;
			}
			if (withWeapon == null)
			{
				withWeapon = s;
			}
			if (requirementsMet(s))
			{
				a.style = s;
				a.styleReason = s == order.get(0) ? "aanbevolen voor deze task" : "beste stijl met wat je hebt";
				return;
			}
		}
		a.style = withWeapon != null ? withWeapon : order.get(0);
		a.styleReason = "aanbevolen voor deze task";
	}

	private boolean requirementsMet(Style s)
	{
		for (Slot slot : Slot.values())
		{
			TaskInfo.Requirement r = requirement(s, slot);
			if (r != null && firstOwned(r.getOptions(), false) == null)
			{
				return false;
			}
		}
		return true;
	}

	/** Verplichting uit de task, of de anti-dragon shield als je geen super antifire hebt. */
	private TaskInfo.Requirement requirement(Style s, Slot slot)
	{
		TaskInfo.Requirement r = task.getRequired(s, slot);
		if (r == null && slot == Slot.SHIELD && dragonShieldNeeded)
		{
			return new TaskInfo.Requirement(ANTI_DRAGON_SHIELDS,
				"Anti-dragon shield tegen drakenvuur (niet nodig met super antifire)");
		}
		return r;
	}

	// ================================================================== locaties

	private void chooseLocations(Advice a)
	{
		List<Location> locs = new ArrayList<>(task.getLocations());
		boolean konar = opt.konarArea != null && !opt.konarArea.trim().isEmpty();
		if (konar)
		{
			List<Location> matching = new ArrayList<>();
			for (Location l : locs)
			{
				if (konarMatches(opt.konarArea, l.getName()))
				{
					matching.add(l);
				}
			}
			if (matching.isEmpty())
			{
				a.warnings.add("Konar stuurt je naar " + opt.konarArea + "; die plek staat niet in mijn lijst. Hieronder de andere plekken.");
				konar = false;
			}
			else
			{
				locs = matching;
			}
		}
		List<Location> sorted = new ArrayList<>(locs);
		Comparator<Location> cmp = Comparator.comparingInt(l -> 0);
		if (opt.preferKourend)
		{
			cmp = cmp.thenComparingInt(l -> l.isKourend() ? 0 : 1);
		}
		if (opt.useCannon)
		{
			cmp = cmp.thenComparingInt(l -> l.isCannon() ? 0 : 1);
		}
		sorted.sort(cmp);

		if (opt.preferKourend && !sorted.isEmpty() && !sorted.get(0).isKourend())
		{
			a.warnings.add("Deze task kun je niet in Kourend (Catacombs/Karuulm/Chasm) doen.");
		}
		if (opt.useCannon && !sorted.isEmpty() && !sorted.get(0).isCannon())
		{
			a.tips.add("Op " + sorted.get(0).getName() + " kun/hoef je geen cannon te gebruiken.");
		}
		for (Location l : sorted)
		{
			OwnedItems.Entry tele = null;
			for (ItemPattern p : l.getTeleportItems())
			{
				tele = owned.find(p);
				if (tele != null)
				{
					break;
				}
			}
			a.locations.add(new Advice.LocationPick(l, tele == null ? null : tele.getName(), konar));
		}
	}

	static boolean konarMatches(String konarArea, String locationName)
	{
		String k = TaskInfo.normalize(konarArea.replaceFirst("(?i)^the ", ""));
		String n = TaskInfo.normalize(locationName.replaceAll("\\(.*\\)", ""));
		if (k.isEmpty() || n.isEmpty())
		{
			return false;
		}
		if (k.contains(n) || n.contains(k))
		{
			return true;
		}
		int len = Math.min(10, Math.min(k.length(), n.length()));
		return k.substring(0, len).equals(n.substring(0, len));
	}

	// ================================================================== gear

	private Chosen chooseGear(Advice a)
	{
		Style s = a.style;
		Chosen weapon = pickWeapon(s);

		for (Slot slot : Slot.values())
		{
			switch (slot)
			{
				case WEAPON:
					addWeapon(a, s, weapon);
					break;
				case SHIELD:
					if (weapon != null && weapon.gear.isTwoHanded() && requirement(s, Slot.SHIELD) == null)
					{
						a.gear.add(new Advice.GearPick(slot, null, -1, null, "leeg: tweehandig wapen", false));
					}
					else
					{
						addSlot(a, s, slot, GearData.tiers(s, slot));
					}
					break;
				case AMMO:
					addAmmo(a, s, weapon);
					break;
				default:
					addSlot(a, s, slot, GearData.tiers(s, slot));
			}
		}
		if (dragonShieldNeeded)
		{
			a.tips.add("Met een super antifire hoef je geen anti-dragon shield te dragen.");
		}
		return weapon;
	}

	private Chosen pickWeapon(Style s)
	{
		boolean oneHanded = requirement(s, Slot.SHIELD) != null;
		TaskInfo.Requirement req = task.getRequired(s, Slot.WEAPON);
		if (req != null)
		{
			return firstOwned(req.getOptions(), oneHanded);
		}
		Chosen pref = firstOwned(task.getPreferred(s, Slot.WEAPON), oneHanded);
		if (pref != null)
		{
			return pref;
		}
		// Tier-lijst: hoger in de lijst = beter; een wapen dat de zwakte raakt krijgt 3 plaatsen voorsprong.
		AttackType weak = weakness(s);
		List<Gear> tiers = GearData.tiers(s, Slot.WEAPON);
		Chosen best = null;
		int bestScore = Integer.MIN_VALUE;
		for (int i = 0; i < tiers.size(); i++)
		{
			Gear g = tiers.get(i);
			if (oneHanded && g.isTwoHanded())
			{
				continue;
			}
			OwnedItems.Entry e = owned.find(g.getPattern());
			if (e == null)
			{
				continue;
			}
			int score = (tiers.size() - i) + (g.supports(weak) ? 3 : 0);
			if (score > bestScore)
			{
				bestScore = score;
				best = new Chosen(g, e);
			}
		}
		return best;
	}

	private AttackType weakness(Style s)
	{
		AttackType w = task.getWeakness();
		return w != null && w.getStyle() == s ? w : null;
	}

	private void addWeapon(Advice a, Style s, Chosen weapon)
	{
		TaskInfo.Requirement req = task.getRequired(s, Slot.WEAPON);
		if (weapon == null)
		{
			List<Gear> opts = req != null ? req.getOptions() : GearData.tiers(s, Slot.WEAPON);
			String sugg = req != null ? labels(opts) : "bijv. " + opts.get(opts.size() - 1).getPattern().getLabel();
			a.gear.add(new Advice.GearPick(Slot.WEAPON, null, -1, sugg, req != null ? req.getReason() : null, req != null));
			a.warnings.add(req != null
				? "Verplicht wapen ontbreekt: " + labels(req.getOptions()) + " (" + req.getReason() + ")."
				: "Geen " + s.getLabel() + "-wapen gevonden in je bank.");
			return;
		}
		String note = weapon.gear.getNote();
		if (req != null)
		{
			note = note == null ? req.getReason() : req.getReason() + "; " + note;
		}
		a.gear.add(new Advice.GearPick(Slot.WEAPON, weapon.entry.getName(), weapon.entry.getId(), null, note, false));
	}

	private void addAmmo(Advice a, Style s, Chosen weapon)
	{
		TaskInfo.Requirement req = requirement(s, Slot.AMMO);
		if (req != null)
		{
			addRequired(a, Slot.AMMO, req);
			return;
		}
		if (weapon != null && weapon.gear.getAmmo() != Gear.Ammo.NONE)
		{
			List<Gear> ammo = GearData.ammo(weapon.gear.getAmmo());
			Chosen c = firstOwned(ammo, false);
			if (c == null)
			{
				a.gear.add(new Advice.GearPick(Slot.AMMO, null, -1, "bijv. " + ammo.get(ammo.size() - 1).getPattern().getLabel(),
					"munitie voor je " + weapon.entry.getName(), false));
				a.warnings.add("Geen munitie gevonden voor je " + weapon.entry.getName() + ".");
			}
			else
			{
				a.gear.add(new Advice.GearPick(Slot.AMMO, c.entry.getName(), c.entry.getId(), null, null, false));
			}
			return;
		}
		if (weapon != null && weapon.gear.supports(AttackType.LIGHT))
		{
			a.gear.add(new Advice.GearPick(Slot.AMMO, null, -1, null, "darts zitten in je blowpipe", false));
			return;
		}
		Chosen c = firstOwned(GearData.tiers(s, Slot.AMMO), false);
		a.gear.add(new Advice.GearPick(Slot.AMMO, c == null ? null : c.entry.getName(), c == null ? -1 : c.entry.getId(),
			null, null, false));
	}

	private void addSlot(Advice a, Style s, Slot slot, List<Gear> tiers)
	{
		TaskInfo.Requirement req = requirement(s, slot);
		if (req != null)
		{
			addRequired(a, slot, req);
			return;
		}
		Chosen c = firstOwned(task.getPreferred(s, slot), false);
		if (c == null)
		{
			c = firstOwned(tiers, false);
		}
		if (c == null)
		{
			String sugg = tiers.isEmpty() ? null : "bijv. " + tiers.get(tiers.size() - 1).getPattern().getLabel();
			a.gear.add(new Advice.GearPick(slot, null, -1, sugg, null, false));
			return;
		}
		a.gear.add(new Advice.GearPick(slot, c.entry.getName(), c.entry.getId(), null, c.gear.getNote(), false));
	}

	private void addRequired(Advice a, Slot slot, TaskInfo.Requirement req)
	{
		Chosen c = firstOwned(req.getOptions(), false);
		if (c == null)
		{
			a.gear.add(new Advice.GearPick(slot, null, -1, labels(req.getOptions()), req.getReason(), true));
			a.warnings.add("Verplicht: " + labels(req.getOptions()) + " (" + req.getReason() + "). Niet gevonden in je bank.");
		}
		else
		{
			a.gear.add(new Advice.GearPick(slot, c.entry.getName(), c.entry.getId(), null, req.getReason(), false));
		}
	}

	private Chosen firstOwned(List<Gear> list, boolean oneHanded)
	{
		for (Gear g : list)
		{
			if (oneHanded && g.isTwoHanded())
			{
				continue;
			}
			OwnedItems.Entry e = owned.find(g.getPattern());
			if (e != null)
			{
				return new Chosen(g, e);
			}
		}
		return null;
	}

	private static String labels(List<Gear> list)
	{
		StringBuilder sb = new StringBuilder();
		for (Gear g : list)
		{
			if (sb.length() > 0)
			{
				sb.append(" / ");
			}
			sb.append(g.getPattern().getLabel());
		}
		return sb.toString();
	}

	// ================================================================== aanvalstype

	private void attackAdvice(Advice a, Chosen weapon)
	{
		Style s = a.style;
		if (weapon == null)
		{
			a.attackAdvice = null;
			return;
		}
		String name = weapon.entry.getName();
		AttackType weak = weakness(s);
		StringBuilder sb = new StringBuilder();
		switch (s)
		{
			case MELEE:
			{
				List<AttackType> types = weapon.gear.getTypes();
				if (weak != null && weapon.gear.supports(weak))
				{
					sb.append("Kies een ").append(weak.getLabel()).append("-aanval: dit monster is zwak voor ")
						.append(weak.getLabel()).append('.');
				}
				else
				{
					if (!types.isEmpty())
					{
						sb.append("Kies een ").append(types.get(0).getLabel()).append("-aanval (beste van je ")
							.append(name).append(").");
					}
					if (weak != null)
					{
						Chosen alt = bestSupporting(s, weak);
						sb.append(" Let op: dit monster is zwak voor ").append(weak.getLabel()).append("; ");
						sb.append(alt != null
							? "je " + alt.entry.getName() + " kan dat wel."
							: "je hebt geen " + weak.getLabel() + "-wapen (bijv. Abyssal bludgeon of Dragon warhammer).");
					}
				}
				sb.append(" Aggressive = Strength-XP, Accurate = Attack-XP, Defensive = Defence-XP, Controlled = verdeeld.");
				break;
			}
			case RANGED:
			{
				List<AttackType> types = weapon.gear.getTypes();
				sb.append("Zet je ").append(name).append(" op Rapid (snelste aanval); Longrange geeft ook Defence-XP.");
				if (!types.isEmpty())
				{
					sb.append(" Type: ").append(types.get(0).getLabel()).append('.');
				}
				if (weak != null && !weapon.gear.supports(weak))
				{
					sb.append(" Dit monster is zwak voor ").append(weak.getLabel()).append('.');
				}
				break;
			}
			case MAGIC:
			{
				String note = weapon.gear.getNote();
				if (note != null && note.toLowerCase(Locale.ROOT).contains("autocast"))
				{
					sb.append("Stel autocast in op je ").append(name).append(": ").append(note).append('.');
					sb.append(" Neem runes mee (rune pouch).");
				}
				else
				{
					sb.append("Je ").append(name).append(" heeft een eigen spell: kies Accurate (of Longrange voor Defence-XP).");
				}
				if (task.getWeakElement() != null)
				{
					String el = task.getWeakElement();
					sb.append(" Dit monster is zwak voor ").append(el).append("-spells: met een gewone staff is ")
						.append(el).append(" Surge/Wave extra sterk.");
				}
				break;
			}
		}
		if (task.getWeakElement() != null && s != Style.MAGIC)
		{
			sb.append(" (Zwak voor ").append(task.getWeakElement()).append("-spells als je magic gebruikt.)");
		}
		a.attackAdvice = sb.toString().trim();
	}

	private Chosen bestSupporting(Style s, AttackType t)
	{
		for (Gear g : GearData.tiers(s, Slot.WEAPON))
		{
			if (g.supports(t))
			{
				OwnedItems.Entry e = owned.find(g.getPattern());
				if (e != null)
				{
					return new Chosen(g, e);
				}
			}
		}
		return null;
	}

	// ================================================================== inventaris

	private void chooseSupplies(Advice a, Chosen weapon)
	{
		Location top = a.locations.isEmpty() ? null : a.locations.get(0).location;
		boolean catacombs = top != null && top.getName().startsWith("Catacombs");

		// 1. Verplichte task-items
		for (TaskInfo.Supply sup : task.getSupplies())
		{
			if (sup.isRequired())
			{
				addSupply(a, sup.getLabel(), sup.getOptions(), sup.getAmount(), true, sup.getNote());
			}
		}

		// 2. Teleport naar de locatie
		if (top != null && top.getTeleport() != null)
		{
			Advice.LocationPick lp = a.locations.get(0);
			if (lp.teleportItem != null)
			{
				addSupply(a, "Teleport", top.getTeleportItems(), 1, false, top.getTeleport());
			}
			else
			{
				a.supplies.add(new Advice.SupplyPick("Teleport", null, -1, 0, 1, false, top.getTeleport()));
			}
		}

		// 3. Food
		int food = task.getFood() >= 0 ? task.getFood() : opt.food;
		if (food > 0)
		{
			addSupply(a, "Food", patterns(FOOD), food, false, null);
		}

		// 4. Prayer
		if (task.isPrayerPots() && task.getPrayer() != null && opt.prayerPots > 0)
		{
			int n = catacombs ? Math.max(1, opt.prayerPots / 2) : opt.prayerPots;
			addSupply(a, "Prayer", patterns("Prayer potion(4)", "Super restore(4)", "re:Prayer potion\\([1-3]\\)",
				"re:Super restore\\([1-3]\\)"), n, false,
				"voor " + task.getPrayer() + (catacombs ? " (minder nodig: botten geven prayer terug)" : ""));
		}

		// 5. Boost
		switch (a.style)
		{
			case MELEE:
				addSupply(a, "Boost", patterns("Divine super combat potion(4)", "Super combat potion(4)",
					"Super strength(4)", "Combat potion(4)", "Strength potion(4)"), 1, false, null);
				break;
			case RANGED:
				addSupply(a, "Boost", patterns("Divine ranging potion(4)", "Divine bastion potion(4)",
					"Bastion potion(4)", "Ranging potion(4)"), 1, false, null);
				break;
			case MAGIC:
				addSupply(a, "Boost", patterns("Saturated heart", "Imbued heart", "Divine magic potion(4)",
					"Forgotten brew(4)", "Divine battlemage potion(4)", "Battlemage potion(4)", "Magic potion(4)"),
					1, false, null);
				break;
		}

		// 6. Antifire
		if (task.isDragonfire())
		{
			addSupply(a, "Antifire", patterns("Extended super antifire(4)", "Super antifire potion(4)",
				"Extended antifire(4)", "Antifire potion(4)"), 2, true,
				dragonShieldNeeded ? "samen met je anti-dragon shield" : "super antifire: geen schild nodig");
		}

		// 7. Antipoison / antivenom
		if (task.isVenom())
		{
			addSupply(a, "Anti-venom", patterns("Anti-venom+(4)", "Anti-venom(4)"), 1, true, null);
		}
		else if (task.isPoison())
		{
			addSupply(a, "Antipoison", patterns("Anti-venom+(4)", "Anti-venom(4)", "Antidote++(4)", "Antidote+(4)",
				"Superantipoison(4)", "Antipoison(4)"), 1, false, null);
		}

		// 8. Cannon
		if (opt.useCannon && top != null && top.isCannon())
		{
			addCannon(a);
		}

		// 9. Overige task-items (bijv. waterskins)
		for (TaskInfo.Supply sup : task.getSupplies())
		{
			if (!sup.isRequired())
			{
				addSupply(a, sup.getLabel(), sup.getOptions(), sup.getAmount(), false, sup.getNote());
			}
		}

		// 10. Runes voor autocast
		if (a.style == Style.MAGIC && weapon != null && weapon.gear.getNote() != null
			&& weapon.gear.getNote().toLowerCase(Locale.ROOT).contains("autocast"))
		{
			addSupply(a, "Rune pouch", patterns("Divine rune pouch", "Rune pouch"), 1, false,
				"runes voor je autocast-spell");
		}

		// 11. Weg-teleport
		addSupply(a, "Terug", patterns("re:Construct\\. cape(\\(t\\))?", "re:Max cape", "Teleport to house",
			"re:Ring of dueling\\(\\d\\)"), 1, false, "naar huis of bank als het misgaat");

		// 12. Handig, alleen als je het hebt
		addOptional(a, "Bonecrusher", "Bonecrusher necklace", "Bonecrusher");
		addOptional(a, "Ash sanctifier", "Ash sanctifier");
		addOptional(a, "Herb sack", "Open herb sack", "Herb sack");
		addOptional(a, "Gem bag", "Open gem bag", "Gem bag");
		if (top != null && top.isMulti())
		{
			a.tips.add(top.getName() + " is multi-combat: een multi-wapen of burst/barrage is daar extra snel.");
		}
	}

	private void addSupply(Advice a, String label, List<ItemPattern> options, int amount, boolean required, String note)
	{
		for (ItemPattern p : options)
		{
			OwnedItems.Entry e = owned.find(p);
			if (e != null)
			{
				a.supplies.add(new Advice.SupplyPick(label, e.getName(), e.getId(), e.getQuantity(), amount, required, note));
				if (e.getQuantity() < amount && required)
				{
					a.warnings.add("Je hebt maar " + e.getQuantity() + "x " + e.getName() + ".");
				}
				return;
			}
		}
		String want = options.isEmpty() ? label : options.get(0).getLabel();
		a.supplies.add(new Advice.SupplyPick(label, null, -1, 0, amount, required,
			note == null ? "niet gevonden, bijv. " + want : note + " (niet gevonden, bijv. " + want + ")"));
		if (required)
		{
			a.warnings.add("Je hebt geen " + want + " (" + label + ").");
		}
	}

	private void addOptional(Advice a, String label, String... names)
	{
		for (ItemPattern p : patterns(names))
		{
			OwnedItems.Entry e = owned.find(p);
			if (e != null)
			{
				a.supplies.add(new Advice.SupplyPick(label, e.getName(), e.getId(), e.getQuantity(), 1, false, "handig"));
				return;
			}
		}
	}

	private void addCannon(Advice a)
	{
		String[] parts = {"Cannon base", "Cannon stand", "Cannon barrels", "Cannon furnace"};
		boolean all = true;
		for (String p : parts)
		{
			OwnedItems.Entry e = owned.find(ItemPattern.of(p));
			if (e == null)
			{
				all = false;
			}
			else
			{
				a.highlightIds.add(e.getId());
			}
		}
		if (all)
		{
			a.supplies.add(new Advice.SupplyPick("Cannon", "Dwarf multicannon (4 delen)", -1, 1, 1, false, null));
		}
		else
		{
			a.supplies.add(new Advice.SupplyPick("Cannon", null, -1, 0, 1, false, "niet alle 4 cannon-delen gevonden"));
		}
		addSupply(a, "Cannonballs", patterns("Granite cannonball", "Cannonball"), 500, false, null);
	}

	private static List<ItemPattern> patterns(String... names)
	{
		List<ItemPattern> l = new ArrayList<>();
		for (String n : names)
		{
			l.add(ItemPattern.of(n));
		}
		return l;
	}
}
