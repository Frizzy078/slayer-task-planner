package com.slayerplanner;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Het resultaat van de planner: wat het paneel laat zien. */
public final class Advice
{
	/** Wat er in één equipment-slot moet. */
	public static final class GearPick
	{
		public final Slot slot;
		/** Naam van het item dat je hebt, of null. */
		public final String item;
		public final int itemId;
		/** Wat je zou kunnen halen als je niets hebt (of wat verplicht is). */
		public final String suggestion;
		public final String note;
		/** Verplicht voor deze task, maar je hebt het niet. */
		public final boolean missingRequired;

		GearPick(Slot slot, String item, int itemId, String suggestion, String note, boolean missingRequired)
		{
			this.slot = slot;
			this.item = item;
			this.itemId = itemId;
			this.suggestion = suggestion;
			this.note = note;
			this.missingRequired = missingRequired;
		}
	}

	/** Iets voor in je inventaris. */
	public static final class SupplyPick
	{
		public final String label;
		/** Naam van het item dat je hebt, of null. */
		public final String item;
		public final int itemId;
		/** Hoeveel je er hebt (bank + inventory + equipment). */
		public final int have;
		public final int amount;
		public final boolean required;
		public final String note;

		SupplyPick(String label, String item, int itemId, int have, int amount, boolean required, String note)
		{
			this.label = label;
			this.item = item;
			this.itemId = itemId;
			this.have = have;
			this.amount = amount;
			this.required = required;
			this.note = note;
		}
	}

	/** Een locatie, met de teleport die je hebt. */
	public static final class LocationPick
	{
		public final Location location;
		public final String teleportItem;
		public final boolean konarMatch;

		LocationPick(Location location, String teleportItem, boolean konarMatch)
		{
			this.location = location;
			this.teleportItem = teleportItem;
			this.konarMatch = konarMatch;
		}
	}

	public String taskName;
	public int amount = -1;
	public String konarArea;
	/** false = we kennen deze task niet en geven algemeen advies. */
	public boolean known;
	public Style style;
	public String styleReason;
	/** Welk aanvalstype en welke combat-optie je kiest. */
	public String attackAdvice;
	public String prayer;
	public final List<LocationPick> locations = new ArrayList<>();
	public final List<GearPick> gear = new ArrayList<>();
	public final List<SupplyPick> supplies = new ArrayList<>();
	public final List<String> warnings = new ArrayList<>();
	public final List<String> tips = new ArrayList<>();
	/** Item-ids die we in de bank markeren. */
	public final Set<Integer> highlightIds = new LinkedHashSet<>();

	public GearPick gear(Slot slot)
	{
		for (GearPick p : gear)
		{
			if (p.slot == slot)
			{
				return p;
			}
		}
		return null;
	}
}
