package com.slayerplanner;

import java.util.List;
import net.runelite.api.Client;
import net.runelite.api.gameval.DBTableID;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;

/**
 * Leest je huidige slayer task rechtstreeks uit het spel (varps + game-database),
 * zonder afhankelijk te zijn van een andere plugin. Alleen op de client thread aanroepen.
 */
final class SlayerTaskReader
{
	/** Task-id die betekent: "boss task" (de boss staat in een aparte varbit). */
	private static final int BOSS_TASK = 98;

	static final class Task
	{
		final String name;
		final int amount;
		/** Konar-locatie, of null. */
		final String area;

		Task(String name, int amount, String area)
		{
			this.name = name;
			this.amount = amount;
			this.area = area;
		}
	}

	private SlayerTaskReader()
	{
	}

	/** De huidige task, of null als je geen task hebt. */
	static Task read(Client client)
	{
		int amount = client.getVarpValue(VarPlayerID.SLAYER_COUNT);
		if (amount <= 0)
		{
			return null;
		}
		int taskId = client.getVarpValue(VarPlayerID.SLAYER_TARGET);
		Integer row = taskRow(client, taskId);
		if (row == null)
		{
			return null;
		}
		String name = string(client.getDBTableField(row, DBTableID.SlayerTask.COL_NAME_UPPERCASE, 0));
		if (name == null)
		{
			return null;
		}
		return new Task(name, amount, area(client));
	}

	private static Integer taskRow(Client client, int taskId)
	{
		if (taskId == BOSS_TASK)
		{
			int boss = client.getVarbitValue(VarbitID.SLAYER_TARGET_BOSSID);
			List<Integer> rows = client.getDBRowsByValue(DBTableID.SlayerTaskSublist.ID,
				DBTableID.SlayerTaskSublist.COL_TASK_SUBTABLE_ID, 0, boss);
			if (rows.isEmpty())
			{
				return null;
			}
			Object[] f = client.getDBTableField(rows.get(0), DBTableID.SlayerTaskSublist.COL_TASK, 0);
			return f != null && f.length > 0 && f[0] instanceof Integer ? (Integer) f[0] : null;
		}
		List<Integer> rows = client.getDBRowsByValue(DBTableID.SlayerTask.ID, DBTableID.SlayerTask.COL_ID, 0, taskId);
		return rows.isEmpty() ? null : rows.get(0);
	}

	private static String area(Client client)
	{
		int areaId = client.getVarpValue(VarPlayerID.SLAYER_AREA);
		if (areaId <= 0)
		{
			return null;
		}
		List<Integer> rows = client.getDBRowsByValue(DBTableID.SlayerArea.ID, DBTableID.SlayerArea.COL_AREA_ID, 0, areaId);
		if (rows.isEmpty())
		{
			return null;
		}
		return string(client.getDBTableField(rows.get(0), DBTableID.SlayerArea.COL_AREA_NAME_IN_HELPER, 0));
	}

	private static String string(Object[] field)
	{
		return field != null && field.length > 0 && field[0] instanceof String ? (String) field[0] : null;
	}
}
