package com.slayerplanner;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Een item zoals het in de data staat: een exacte naam, of een regex ("re:...") met een leesbaar label.
 * Matchen gebeurt altijd hoofdletter-ongevoelig.
 */
public final class ItemPattern
{
	private final String label;
	private final String exact;
	private final Pattern regex;

	private ItemPattern(String label, String exact, Pattern regex)
	{
		this.label = label;
		this.exact = exact;
		this.regex = regex;
	}

	/** "Abyssal whip" (exact) of "re:Slayer ring \\(\\d\\)" (regex, label = zonder "re:"). */
	public static ItemPattern of(String spec)
	{
		if (spec.startsWith("re:"))
		{
			String re = spec.substring(3);
			return new ItemPattern(re.replace("\\", "").replace(".*", ""),
				null, Pattern.compile(re, Pattern.CASE_INSENSITIVE));
		}
		return new ItemPattern(spec, spec.toLowerCase(Locale.ROOT), null);
	}

	/** Regex met een eigen label, bijv. labeled("Slayer helmet (i)", ".*slayer helmet \\(i\\)"). */
	public static ItemPattern labeled(String label, String regex)
	{
		return new ItemPattern(label, null, Pattern.compile(regex, Pattern.CASE_INSENSITIVE));
	}

	public boolean matches(String itemName)
	{
		if (itemName == null)
		{
			return false;
		}
		if (exact != null)
		{
			return exact.equals(itemName.toLowerCase(Locale.ROOT));
		}
		return regex.matcher(itemName).matches();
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
