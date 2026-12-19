package com.slayerplanner;

/** Equipment-slots, in de volgorde waarin ze in het paneel staan. */
public enum Slot
{
	HEAD("Hoofd"),
	CAPE("Cape"),
	NECK("Amulet"),
	WEAPON("Wapen"),
	SHIELD("Schild"),
	AMMO("Ammo"),
	BODY("Body"),
	LEGS("Legs"),
	HANDS("Handen"),
	FEET("Voeten"),
	RING("Ring");

	private final String label;

	Slot(String label)
	{
		this.label = label;
	}

	public String getLabel()
	{
		return label;
	}
}
