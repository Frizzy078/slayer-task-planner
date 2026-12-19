package com.slayerplanner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Een plek waar je een task kunt doen. */
public final class Location
{
	private final String name;
	private final String note;
	private final boolean kourend;
	private final boolean cannon;
	private final boolean multi;
	private final String teleport;
	private final List<ItemPattern> teleportItems;

	private Location(String name, String note, boolean kourend, boolean cannon, boolean multi, String teleport,
		List<ItemPattern> teleportItems)
	{
		this.name = name;
		this.note = note;
		this.kourend = kourend;
		this.cannon = cannon;
		this.multi = multi;
		this.teleport = teleport;
		this.teleportItems = teleportItems;
	}

	public static Location of(String name)
	{
		return new Location(name, null, false, false, false, null, Collections.emptyList());
	}

	public Location note(String n)
	{
		return new Location(name, n, kourend, cannon, multi, teleport, teleportItems);
	}

	public Location kourend()
	{
		return new Location(name, note, true, cannon, multi, teleport, teleportItems);
	}

	public Location cannon()
	{
		return new Location(name, note, kourend, true, multi, teleport, teleportItems);
	}

	public Location multi()
	{
		return new Location(name, note, kourend, cannon, true, teleport, teleportItems);
	}

	/** Teleport-uitleg plus items die we in je bank zoeken (beste eerst). */
	public Location tele(String text, String... items)
	{
		List<ItemPattern> l = new ArrayList<>();
		for (String s : items)
		{
			l.add(ItemPattern.of(s));
		}
		return new Location(name, note, kourend, cannon, multi, text, Collections.unmodifiableList(l));
	}

	public String getName()
	{
		return name;
	}

	public String getNote()
	{
		return note;
	}

	public boolean isKourend()
	{
		return kourend;
	}

	public boolean isCannon()
	{
		return cannon;
	}

	public boolean isMulti()
	{
		return multi;
	}

	public String getTeleport()
	{
		return teleport;
	}

	public List<ItemPattern> getTeleportItems()
	{
		return teleportItems;
	}
}
