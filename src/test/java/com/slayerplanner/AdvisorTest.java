package com.slayerplanner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class AdvisorTest
{
	private static OwnedItems owned(String... names)
	{
		OwnedItems o = new OwnedItems();
		int id = 1;
		for (String n : names)
		{
			int qty = 1;
			int x = n.indexOf(" x");
			if (x > 0 && n.substring(x + 2).matches("\\d+"))
			{
				qty = Integer.parseInt(n.substring(x + 2));
				n = n.substring(0, x);
			}
			o.add(id++, n, qty);
		}
		return o;
	}

	private static Advice advise(String task, OwnedItems o, Advisor.Options opt)
	{
		TaskInfo t = TaskData.find(task);
		assertNotNull("onbekende task " + task, t);
		return Advisor.advise(t, true, o, opt);
	}

	@Test
	public void findsTasksByGameName()
	{
		assertNotNull(TaskData.find("Abyssal demons"));
		assertNotNull(TaskData.find("abyssal demon"));
		assertNotNull(TaskData.find("Black dragons"));
		assertNotNull(TaskData.find("Kalphite"));
		assertNull(TaskData.find("Goblins"));
	}

	@Test
	public void gargoylesPreferCrushWeaponAndNeedHammer()
	{
		Advice a = advise("Gargoyles", owned("Abyssal whip", "Abyssal bludgeon", "Rock hammer", "Shark x20"),
			new Advisor.Options());
		assertEquals(Style.MELEE, a.style);
		assertEquals("Abyssal bludgeon", a.gear(Slot.WEAPON).item);
		assertTrue(a.attackAdvice, a.attackAdvice.contains("Crush"));
		assertTrue(a.supplies.stream().anyMatch(s -> "Rock hammer".equals(s.item)));
		// bludgeon is tweehandig: schild leeg
		assertNull(a.gear(Slot.SHIELD).item);
	}

	@Test
	public void gargoylesWarnWhenNoCrushWeapon()
	{
		Advice a = advise("Gargoyles", owned("Abyssal whip"), new Advisor.Options());
		assertEquals("Abyssal whip", a.gear(Slot.WEAPON).item);
		assertTrue(a.attackAdvice, a.attackAdvice.contains("zwak voor Crush"));
		assertTrue(a.warnings.stream().anyMatch(w -> w.contains("Rock hammer")));
	}

	@Test
	public void kuraskNeedsLeafBladed()
	{
		Advice a = advise("Kurask", owned("Abyssal whip", "Leaf-bladed sword"), new Advisor.Options());
		assertEquals("Leaf-bladed sword", a.gear(Slot.WEAPON).item);
	}

	@Test
	public void bansheesNeedEarmuffsOrSlayerHelm()
	{
		Advice a = advise("Banshees", owned("Abyssal whip", "Helm of neitiznot"), new Advisor.Options());
		assertTrue(a.gear(Slot.HEAD).missingRequired);
		Advice b = advise("Banshees", owned("Abyssal whip", "Helm of neitiznot", "Black slayer helmet (i)"),
			new Advisor.Options());
		assertEquals("Black slayer helmet (i)", b.gear(Slot.HEAD).item);
	}

	@Test
	public void dragonsWithoutSuperAntifireNeedShieldAndOneHandedWeapon()
	{
		Advice a = advise("Blue dragons", owned("Abyssal bludgeon", "Abyssal whip", "Anti-dragon shield",
			"Antifire potion(4) x3"), new Advisor.Options());
		assertEquals("Abyssal whip", a.gear(Slot.WEAPON).item);
		assertEquals("Anti-dragon shield", a.gear(Slot.SHIELD).item);

		Advice b = advise("Blue dragons", owned("Abyssal bludgeon", "Extended super antifire(4) x2"),
			new Advisor.Options());
		assertEquals("Abyssal bludgeon", b.gear(Slot.WEAPON).item);
	}

	@Test
	public void demonsPreferArclight()
	{
		Advice a = advise("Greater demons", owned("Abyssal whip", "Arclight"), new Advisor.Options());
		assertEquals("Arclight", a.gear(Slot.WEAPON).item);
	}

	@Test
	public void kourendPreferenceAndKonar()
	{
		Advisor.Options opt = new Advisor.Options();
		opt.preferKourend = true;
		Advice a = advise("Hellhounds", owned("Abyssal whip"), opt);
		assertEquals("Catacombs of Kourend", a.locations.get(0).location.getName());

		Advisor.Options cannon = new Advisor.Options();
		cannon.useCannon = true;
		Advice b = advise("Hellhounds", owned("Abyssal whip", "Cannon base", "Cannon stand", "Cannon barrels",
			"Cannon furnace", "Cannonball x1000"), cannon);
		assertEquals("Stronghold Slayer Cave", b.locations.get(0).location.getName());
		assertTrue(b.supplies.stream().anyMatch(s -> "Cannon".equals(s.label) && s.item != null));

		Advisor.Options konar = new Advisor.Options();
		konar.konarArea = "Taverley Dungeon";
		Advice c = advise("Black demons", owned("Abyssal whip"), konar);
		assertEquals(1, c.locations.size());
		assertEquals("Taverley Dungeon", c.locations.get(0).location.getName());
	}

	@Test
	public void rangedPicksAmmoForWeapon()
	{
		Advisor.Options opt = new Advisor.Options();
		opt.style = Style.RANGED;
		Advice a = advise("Smoke devils", owned("Rune crossbow", "Broad bolts x500", "Runite bolts x200", "Facemask"), opt);
		assertEquals("Rune crossbow", a.gear(Slot.WEAPON).item);
		assertEquals("Runite bolts", a.gear(Slot.AMMO).item);
		assertTrue(a.attackAdvice, a.attackAdvice.contains("Rapid"));
	}

	@Test
	public void autoStyleSkipsStyleWithoutWeapon()
	{
		// Smoke devils: ranged eerst, maar zonder ranged wapen wordt het melee
		Advice a = advise("Smoke devils", owned("Abyssal whip", "Facemask"), new Advisor.Options());
		assertEquals(Style.MELEE, a.style);
		assertFalse(a.gear(Slot.HEAD).missingRequired);
	}

	@Test
	public void fireGiantsMentionWaterWeakness()
	{
		Advisor.Options opt = new Advisor.Options();
		opt.style = Style.MAGIC;
		Advice a = advise("Fire giants", owned("Staff of fire"), opt);
		assertTrue(a.attackAdvice, a.attackAdvice.contains("Water"));
	}

	@Test
	public void konarMatching()
	{
		assertTrue(Advisor.konarMatches("the Catacombs of Kourend", "Catacombs of Kourend"));
		assertTrue(Advisor.konarMatches("Slayer Tower", "Slayer Tower (Morytania)"));
		assertFalse(Advisor.konarMatches("Taverley Dungeon", "Brimhaven Dungeon"));
	}
}
