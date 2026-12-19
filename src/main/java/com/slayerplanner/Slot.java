package com.slayerplanner;

/** Equipment-slots, in de volgorde waarin ze in het paneel staan. */
public enum Slot
{
	HEAD("Head"),
	CAPE("Cape"),
	NECK("Neck"),
	WEAPON("Weapon"),
	SHIELD("Shield"),
	AMMO("Ammo"),
	BODY("Body"),
	LEGS("Legs"),
	HANDS("Hands"),
	FEET("Feet"),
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
