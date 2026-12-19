package com.slayerplanner;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup(SlayerPlannerConfig.GROUP)
public interface SlayerPlannerConfig extends Config
{
	String GROUP = "slayerplanner";

	@ConfigItem(
		keyName = "preferKourend",
		name = "Prefer Kourend",
		description = "Put the Catacombs of Kourend / Karuulm / Chasm of Fire first when the task can be done there",
		position = 1
	)
	default boolean preferKourend()
	{
		return false;
	}

	@ConfigItem(
		keyName = "useCannon",
		name = "Use cannon",
		description = "Put cannon-friendly spots first and add the cannon to your inventory",
		position = 2
	)
	default boolean useCannon()
	{
		return false;
	}

	@Range(min = 0, max = 28)
	@ConfigItem(
		keyName = "food",
		name = "Food amount",
		description = "How much food to bring by default",
		position = 3
	)
	default int food()
	{
		return 10;
	}

	@Range(min = 0, max = 28)
	@ConfigItem(
		keyName = "prayerPots",
		name = "Prayer potions",
		description = "How many prayer potions/super restores to bring when the task needs prayer",
		position = 4
	)
	default int prayerPots()
	{
		return 4;
	}

	@ConfigItem(
		keyName = "highlightBank",
		name = "Highlight in bank",
		description = "Highlight the recommended gear and items in your bank",
		position = 5
	)
	default boolean highlightBank()
	{
		return true;
	}

	@Alpha
	@ConfigItem(
		keyName = "highlightColor",
		name = "Highlight color",
		description = "Color of the bank highlight",
		position = 6
	)
	default Color highlightColor()
	{
		return new Color(255, 170, 0, 220);
	}
}
