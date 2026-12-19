package com.slayerplanner;

/** Aanvalstype van een wapen, en waar een monster zwak voor kan zijn. */
public enum AttackType
{
	STAB("Stab", Style.MELEE),
	SLASH("Slash", Style.MELEE),
	CRUSH("Crush", Style.MELEE),
	LIGHT("Light (darts/knives)", Style.RANGED),
	STANDARD("Standard (arrows)", Style.RANGED),
	HEAVY("Heavy (bolts)", Style.RANGED);

	private final String label;
	private final Style style;

	AttackType(String label, Style style)
	{
		this.label = label;
		this.style = style;
	}

	public String getLabel()
	{
		return label;
	}

	public Style getStyle()
	{
		return style;
	}
}
