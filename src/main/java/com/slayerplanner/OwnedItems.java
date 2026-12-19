package com.slayerplanner;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Alles wat je hebt (bank + inventory + equipment), op naam. */
public final class OwnedItems
{
	public static final class Entry
	{
		private final int id;
		private final String name;
		private int quantity;

		Entry(int id, String name, int quantity)
		{
			this.id = id;
			this.name = name;
			this.quantity = quantity;
		}

		public int getId()
		{
			return id;
		}

		public String getName()
		{
			return name;
		}

		public int getQuantity()
		{
			return quantity;
		}
	}

	private final Map<String, Entry> byName = new LinkedHashMap<>();

	public void add(int id, String name, int quantity)
	{
		if (name == null || name.isEmpty() || "null".equalsIgnoreCase(name) || quantity <= 0)
		{
			return;
		}
		String key = name.toLowerCase(Locale.ROOT);
		Entry existing = byName.get(key);
		if (existing != null)
		{
			existing.quantity += quantity;
		}
		else
		{
			byName.put(key, new Entry(id, name, quantity));
		}
	}

	public boolean isEmpty()
	{
		return byName.isEmpty();
	}

	public Collection<Entry> all()
	{
		return Collections.unmodifiableCollection(byName.values());
	}

	/** Eerste item dat op het patroon matcht (bij een regex: het item waar je het meeste van hebt). */
	public Entry find(ItemPattern pattern)
	{
		Entry best = null;
		for (Entry e : byName.values())
		{
			if (pattern.matches(e.name) && (best == null || e.quantity > best.quantity))
			{
				best = e;
			}
		}
		return best;
	}

	/** Alle items die op het patroon matchen (bijv. alle doses van een potion). */
	public List<Entry> findAll(ItemPattern pattern)
	{
		List<Entry> out = new ArrayList<>();
		for (Entry e : byName.values())
		{
			if (pattern.matches(e.name))
			{
				out.add(e);
			}
		}
		return out;
	}

	/** Eerste patroon uit de lijst (beste eerst) dat je hebt. */
	public Entry findFirst(List<ItemPattern> patterns)
	{
		for (ItemPattern p : patterns)
		{
			Entry e = find(p);
			if (e != null)
			{
				return e;
			}
		}
		return null;
	}
}
