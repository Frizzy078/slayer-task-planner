package com.slayerplanner;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

/** Start RuneLite met deze plugin (gebruikt door ./gradlew run). */
public class SlayerPlannerPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(SlayerPlannerPlugin.class);
		RuneLite.main(args);
	}
}
