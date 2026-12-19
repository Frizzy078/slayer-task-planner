package com.slayerplanner;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Een stuk gear in een tier-lijst. */
public final class Gear
{
	/** Welke munitie een wapen gebruikt. */
	public enum Ammo
	{
		NONE, ARROWS, MSB_ARROWS, BOLTS
	}

	private final ItemPattern pattern;
	private final boolean twoHanded;
	private final Ammo ammo;
	/** Extra uitleg, bijv. "autocast Magic Dart". */
	private final String note;
	/** Aanvalstypes van een wapen; het eerste is het hoofdtype. Leeg voor niet-wapens en magic. */
	private final List<AttackType> types;

	private Gear(ItemPattern pattern, boolean twoHanded, Ammo ammo, String note, List<AttackType> types)
	{
		this.pattern = pattern;
		this.twoHanded = twoHanded;
		this.ammo = ammo;
		this.note = note;
		this.types = types;
	}

	public static Gear of(String spec)
	{
		return new Gear(ItemPattern.of(spec), false, Ammo.NONE, null, Collections.emptyList());
	}

	public static Gear of(String label, String regex)
	{
		return new Gear(ItemPattern.labeled(label, regex), false, Ammo.NONE, null, Collections.emptyList());
	}

	public Gear twoHanded()
	{
		return new Gear(pattern, true, ammo, note, types);
	}

	public Gear ammo(Ammo a)
	{
		return new Gear(pattern, twoHanded, a, note, types);
	}

	public Gear note(String n)
	{
		return new Gear(pattern, twoHanded, ammo, n, types);
	}

	/** Aanvalstypes, hoofdtype eerst. */
	public Gear types(AttackType... t)
	{
		return new Gear(pattern, twoHanded, ammo, note, Collections.unmodifiableList(Arrays.asList(t)));
	}

	public ItemPattern getPattern()
	{
		return pattern;
	}

	public boolean isTwoHanded()
	{
		return twoHanded;
	}

	public Ammo getAmmo()
	{
		return ammo;
	}

	public String getNote()
	{
		return note;
	}

	public List<AttackType> getTypes()
	{
		return types;
	}

	public boolean supports(AttackType t)
	{
		return t != null && types.contains(t);
	}
}
