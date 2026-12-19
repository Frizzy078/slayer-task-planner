package com.slayerplanner;

/** Vechtstijl. */
public enum Style
{
	MELEE("Melee"),
	RANGED("Ranged"),
	MAGIC("Magic");

	private final String label;

	Style(String label)
	{
		this.label = label;
	}

	public String getLabel()
	{
		return label;
	}

	@Override
	public String toString()
	{
		return label;
	}
}
