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
		name = "Voorkeur Kourend",
		description = "Zet Catacombs of Kourend / Karuulm / Chasm of Fire bovenaan als de task daar kan",
		position = 1
	)
	default boolean preferKourend()
	{
		return false;
	}

	@ConfigItem(
		keyName = "useCannon",
		name = "Cannon gebruiken",
		description = "Zet plekken waar een cannon mag bovenaan en zet de cannon in je inventaris",
		position = 2
	)
	default boolean useCannon()
	{
		return false;
	}

	@Range(min = 0, max = 28)
	@ConfigItem(
		keyName = "food",
		name = "Aantal food",
		description = "Hoeveel food je standaard meeneemt",
		position = 3
	)
	default int food()
	{
		return 10;
	}

	@Range(min = 0, max = 28)
	@ConfigItem(
		keyName = "prayerPots",
		name = "Aantal prayer pots",
		description = "Hoeveel prayer potions/super restores je meeneemt als de task prayer vraagt",
		position = 4
	)
	default int prayerPots()
	{
		return 4;
	}

	@ConfigItem(
		keyName = "highlightBank",
		name = "Markeer in bank",
		description = "Markeer de aangeraden gear en items in je bank",
		position = 5
	)
	default boolean highlightBank()
	{
		return true;
	}

	@Alpha
	@ConfigItem(
		keyName = "highlightColor",
		name = "Markeer-kleur",
		description = "Kleur van de markering in de bank",
		position = 6
	)
	default Color highlightColor()
	{
		return new Color(255, 170, 0, 220);
	}
}
