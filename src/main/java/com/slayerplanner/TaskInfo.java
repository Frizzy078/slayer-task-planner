package com.slayerplanner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Alles wat we weten over één slayer task. */
public final class TaskInfo
{
	/** Een item dat je verplicht moet dragen in een slot (bijv. earmuffs, mirror shield). */
	public static final class Requirement
	{
		private final List<Gear> options;
		private final String reason;

		Requirement(List<Gear> options, String reason)
		{
			this.options = options;
			this.reason = reason;
		}

		public List<Gear> getOptions()
		{
			return options;
		}

		public String getReason()
		{
			return reason;
		}
	}

	/** Iets voor in je inventaris. */
	public static final class Supply
	{
		private final String label;
		private final List<ItemPattern> options;
		private final int amount;
		private final boolean required;
		private final String note;

		Supply(String label, List<ItemPattern> options, int amount, boolean required, String note)
		{
			this.label = label;
			this.options = options;
			this.amount = amount;
			this.required = required;
			this.note = note;
		}

		public String getLabel()
		{
			return label;
		}

		public List<ItemPattern> getOptions()
		{
			return options;
		}

		public int getAmount()
		{
			return amount;
		}

		public boolean isRequired()
		{
			return required;
		}

		public String getNote()
		{
			return note;
		}
	}

	private final String name;
	private final List<String> aliases = new ArrayList<>();
	private final List<Style> styles = new ArrayList<>();
	private String prayer;
	private final Map<Style, Map<Slot, List<Gear>>> preferred = new EnumMap<>(Style.class);
	private final Map<Style, Map<Slot, Requirement>> required = new EnumMap<>(Style.class);
	private final List<Supply> supplies = new ArrayList<>();
	private final List<Location> locations = new ArrayList<>();
	private final List<String> tips = new ArrayList<>();
	private boolean dragonfire;
	private boolean poison;
	private boolean venom;
	private boolean prayerPots = true;
	private int food = -1;
	/** Melee- of ranged-type waar het monster zwak voor is, of null. */
	private AttackType weakness;
	/** Magie-element waar het monster zwak voor is ("Fire", "Water", ...), of null. */
	private String weakElement;

	TaskInfo(String name)
	{
		this.name = name;
		for (Style s : Style.values())
		{
			preferred.put(s, new EnumMap<>(Slot.class));
			required.put(s, new EnumMap<>(Slot.class));
		}
	}

	// ------------------------------------------------------------------ builder

	TaskInfo alias(String... names)
	{
		aliases.addAll(Arrays.asList(names));
		return this;
	}

	TaskInfo styles(Style... s)
	{
		styles.addAll(Arrays.asList(s));
		return this;
	}

	TaskInfo prayer(String p)
	{
		prayer = p;
		return this;
	}

	/** Deze items gaan bovenaan de tier-lijst voor deze stijl (sterk tegen dit monster). */
	TaskInfo prefer(Style style, Slot slot, Gear... gear)
	{
		List<Gear> l = preferred.get(style).computeIfAbsent(slot, k -> new ArrayList<>());
		l.addAll(Arrays.asList(gear));
		return this;
	}

	/** Verplicht voor één stijl: alleen deze items zijn goed in dit slot. */
	TaskInfo require(Style style, Slot slot, String reason, Gear... options)
	{
		required.get(style).put(slot, new Requirement(Collections.unmodifiableList(Arrays.asList(options)), reason));
		return this;
	}

	/** Verplicht voor alle stijlen. */
	TaskInfo requireAll(Slot slot, String reason, Gear... options)
	{
		for (Style s : Style.values())
		{
			require(s, slot, reason, options);
		}
		return this;
	}

	TaskInfo needs(String label, String note, String... items)
	{
		supplies.add(new Supply(label, patterns(items), 1, true, note));
		return this;
	}

	TaskInfo bring(String label, int amount, String note, String... items)
	{
		supplies.add(new Supply(label, patterns(items), amount, false, note));
		return this;
	}

	TaskInfo loc(Location... l)
	{
		locations.addAll(Arrays.asList(l));
		return this;
	}

	TaskInfo tip(String t)
	{
		tips.add(t);
		return this;
	}

	TaskInfo dragonfire()
	{
		dragonfire = true;
		return this;
	}

	TaskInfo poison()
	{
		poison = true;
		return this;
	}

	TaskInfo venom()
	{
		venom = true;
		return this;
	}

	TaskInfo noPrayerPots()
	{
		prayerPots = false;
		return this;
	}

	TaskInfo food(int amount)
	{
		food = amount;
		return this;
	}

	TaskInfo weakTo(AttackType t)
	{
		weakness = t;
		return this;
	}

	TaskInfo weakToElement(String element)
	{
		weakElement = element;
		return this;
	}

	private static List<ItemPattern> patterns(String... items)
	{
		List<ItemPattern> l = new ArrayList<>();
		for (String s : items)
		{
			l.add(ItemPattern.of(s));
		}
		return Collections.unmodifiableList(l);
	}

	// ------------------------------------------------------------------ getters

	public String getName()
	{
		return name;
	}

	/** Klopt deze naam (van de game of de Slayer-plugin) bij deze task? */
	public boolean matches(String taskName)
	{
		String n = normalize(taskName);
		if (normalize(name).equals(n))
		{
			return true;
		}
		for (String a : aliases)
		{
			if (normalize(a).equals(n))
			{
				return true;
			}
		}
		return false;
	}

	static String normalize(String s)
	{
		return s == null ? "" : s.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
	}

	public List<Style> getStyles()
	{
		return styles;
	}

	public String getPrayer()
	{
		return prayer;
	}

	public List<Gear> getPreferred(Style style, Slot slot)
	{
		List<Gear> l = preferred.get(style).get(slot);
		return l == null ? Collections.emptyList() : l;
	}

	public Requirement getRequired(Style style, Slot slot)
	{
		return required.get(style).get(slot);
	}

	public List<Supply> getSupplies()
	{
		return supplies;
	}

	public List<Location> getLocations()
	{
		return locations;
	}

	public List<String> getTips()
	{
		return tips;
	}

	public boolean isDragonfire()
	{
		return dragonfire;
	}

	public boolean isPoison()
	{
		return poison;
	}

	public boolean isVenom()
	{
		return venom;
	}

	public boolean isPrayerPots()
	{
		return prayerPots;
	}

	public AttackType getWeakness()
	{
		return weakness;
	}

	public String getWeakElement()
	{
		return weakElement;
	}

	/** Aantal food, of -1 voor de standaard uit de instellingen. */
	public int getFood()
	{
		return food;
	}
}
