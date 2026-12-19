package com.slayerplanner;

import com.google.inject.Provides;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.swing.SwingUtilities;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Item;
import net.runelite.api.ItemComposition;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.ItemContainerChanged;
import net.runelite.api.events.VarbitChanged;
import net.runelite.api.gameval.VarPlayerID;
import net.runelite.api.gameval.VarbitID;
import net.runelite.api.gameval.InventoryID;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.events.RuneScapeProfileChanged;
import net.runelite.client.game.ItemManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.ClientToolbar;
import net.runelite.client.ui.NavigationButton;
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(
	name = "Slayer Task Planner",
	description = "Reads your slayer task and bank: best gear, inventory, attack style and location (incl. Kourend)",
	tags = {"slayer", "task", "gear", "bank", "inventory", "setup", "kourend", "catacombs"}
)
public class SlayerPlannerPlugin extends Plugin
{
	private static final int INVENTORY = InventoryID.INV;
	private static final int EQUIPMENT = InventoryID.WORN;
	private static final int BANK = InventoryID.BANK;

	/** Hier bewaren we je bank zodat het advies ook werkt na een herstart. */
	private static final String SAVED_BANK_KEY = "bank";

	@Inject
	private Client client;

	@Inject
	private ClientThread clientThread;

	@Inject
	private ClientToolbar clientToolbar;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private ItemManager itemManager;

	@Inject
	private ConfigManager configManager;

	@Inject
	private SlayerPlannerConfig config;

	@Inject
	private BankHighlightOverlay bankOverlay;

	private SlayerPlannerPanel panel;
	private NavigationButton navButton;

	/** Laatst bekende inhoud per container (item-id -> aantal). Alleen op de client thread. */
	private final Map<Integer, Map<Integer, Integer>> containers = new HashMap<>();
	private boolean bankFromSave;

	/** Gekozen in het paneel; null = automatisch. */
	private volatile String manualTask;
	private volatile Style manualStyle;
	private volatile Set<Integer> highlightIds = Collections.emptySet();

	@Provides
	SlayerPlannerConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(SlayerPlannerConfig.class);
	}

	@Override
	protected void startUp()
	{
		panel = new SlayerPlannerPanel(this, config);
		navButton = NavigationButton.builder()
			.tooltip("Slayer Task Planner")
			.icon(createIcon())
			.priority(8)
			.panel(panel)
			.build();
		clientToolbar.addNavigation(navButton);
		overlayManager.add(bankOverlay);
		clientThread.invokeLater(this::loadAll);
	}

	@Override
	protected void shutDown()
	{
		clientToolbar.removeNavigation(navButton);
		overlayManager.remove(bankOverlay);
		containers.clear();
		highlightIds = Collections.emptySet();
		bankFromSave = false;
	}

	// ================================================================== events

	@Subscribe
	public void onGameStateChanged(GameStateChanged e)
	{
		if (e.getGameState() == GameState.LOGGED_IN)
		{
			clientThread.invokeLater(this::loadAll);
		}
	}

	@Subscribe
	public void onRuneScapeProfileChanged(RuneScapeProfileChanged e)
	{
		containers.clear();
		clientThread.invokeLater(this::loadAll);
	}

	@Subscribe
	public void onItemContainerChanged(ItemContainerChanged e)
	{
		int id = e.getContainerId();
		if (id != INVENTORY && id != EQUIPMENT && id != BANK)
		{
			return;
		}
		store(id, e.getItemContainer());
		if (id == BANK)
		{
			bankFromSave = false;
			saveBank();
		}
		refresh();
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged e)
	{
		if (SlayerPlannerConfig.GROUP.equals(e.getGroup()) && !SAVED_BANK_KEY.equals(e.getKey()))
		{
			refresh();
		}
	}

	/** Nieuwe task, ander aantal of andere Konar-locatie. */
	@Subscribe
	public void onVarbitChanged(VarbitChanged e)
	{
		int varp = e.getVarpId();
		if (varp == VarPlayerID.SLAYER_COUNT || varp == VarPlayerID.SLAYER_TARGET || varp == VarPlayerID.SLAYER_AREA
			|| e.getVarbitId() == VarbitID.SLAYER_TARGET_BOSSID)
		{
			refresh();
		}
	}

	// ================================================================== paneel

	void setManualTask(String task)
	{
		manualTask = task;
		refresh();
	}

	void setManualStyle(Style style)
	{
		manualStyle = style;
		refresh();
	}

	void setOption(String key, boolean value)
	{
		configManager.setConfiguration(SlayerPlannerConfig.GROUP, key, value);
	}

	Set<Integer> getHighlightIds()
	{
		return highlightIds;
	}

	/** Berekent het advies opnieuw (op de client thread) en zet het in het paneel. */
	void refresh()
	{
		clientThread.invokeLater(() ->
		{
			if (client.getGameState() != GameState.LOGGED_IN)
			{
				SwingUtilities.invokeLater(() -> panel.showMessage("Log in om je slayer task te zien."));
				return;
			}
			SlayerTaskReader.Task current = SlayerTaskReader.read(client);
			String chosen = manualTask != null ? manualTask : current == null ? null : current.name;
			if (chosen == null || chosen.trim().isEmpty())
			{
				SwingUtilities.invokeLater(() -> panel.showMessage(
					"Geen slayer task gevonden. Haal een task bij een slayer master, of kies hierboven een task."));
				highlightIds = Collections.emptySet();
				return;
			}

			TaskInfo info = TaskData.find(chosen);
			boolean known = info != null;
			if (info == null)
			{
				info = TaskData.generic(chosen);
			}

			Advisor.Options opt = new Advisor.Options();
			opt.style = manualStyle;
			opt.preferKourend = config.preferKourend();
			opt.useCannon = config.useCannon();
			opt.food = config.food();
			opt.prayerPots = config.prayerPots();
			// Konar-locatie alleen bij je echte task
			opt.konarArea = manualTask == null && current != null ? current.area : null;

			Advice advice = Advisor.advise(info, known, buildOwned(), opt);
			if (manualTask == null && current != null)
			{
				advice.amount = current.amount;
			}
			if (!containers.containsKey(BANK))
			{
				advice.warnings.add(0, "Open je bank één keer, dan kijk ik ook naar wat daarin zit.");
			}
			else if (bankFromSave)
			{
				advice.tips.add(0, "Bank-inhoud van je vorige bankbezoek.");
			}
			highlightIds = Collections.unmodifiableSet(advice.highlightIds);
			boolean auto = manualTask == null;
			SwingUtilities.invokeLater(() -> panel.showAdvice(advice, auto));
		});
	}

	// ================================================================== items

	private void loadAll()
	{
		if (client.getGameState() != GameState.LOGGED_IN)
		{
			refresh();
			return;
		}
		store(INVENTORY, client.getItemContainer(INVENTORY));
		store(EQUIPMENT, client.getItemContainer(EQUIPMENT));
		ItemContainer bank = client.getItemContainer(BANK);
		if (bank != null)
		{
			store(BANK, bank);
			bankFromSave = false;
		}
		else if (!containers.containsKey(BANK))
		{
			loadSavedBank();
		}
		refresh();
	}

	private void store(int id, ItemContainer c)
	{
		if (c == null)
		{
			return;
		}
		Map<Integer, Integer> items = new HashMap<>();
		for (Item item : c.getItems())
		{
			if (item.getId() <= 0 || item.getQuantity() <= 0)
			{
				continue;
			}
			int canon = itemManager.canonicalize(item.getId());
			items.merge(canon, item.getQuantity(), Integer::sum);
		}
		containers.put(id, items);
	}

	private OwnedItems buildOwned()
	{
		OwnedItems owned = new OwnedItems();
		for (Map<Integer, Integer> items : containers.values())
		{
			for (Map.Entry<Integer, Integer> e : items.entrySet())
			{
				ItemComposition comp = itemManager.getItemComposition(e.getKey());
				owned.add(e.getKey(), comp.getName(), e.getValue());
			}
		}
		return owned;
	}

	private void saveBank()
	{
		Map<Integer, Integer> bank = containers.get(BANK);
		if (bank == null)
		{
			return;
		}
		StringBuilder sb = new StringBuilder();
		for (Map.Entry<Integer, Integer> e : bank.entrySet())
		{
			if (sb.length() > 0)
			{
				sb.append(',');
			}
			sb.append(e.getKey()).append(':').append(e.getValue());
		}
		configManager.setRSProfileConfiguration(SlayerPlannerConfig.GROUP, SAVED_BANK_KEY, sb.toString());
	}

	private void loadSavedBank()
	{
		String saved = configManager.getRSProfileConfiguration(SlayerPlannerConfig.GROUP, SAVED_BANK_KEY);
		if (saved == null || saved.isEmpty())
		{
			return;
		}
		Map<Integer, Integer> items = new HashMap<>();
		for (String part : saved.split(","))
		{
			String[] kv = part.split(":");
			if (kv.length != 2)
			{
				continue;
			}
			try
			{
				items.put(Integer.parseInt(kv[0]), Integer.parseInt(kv[1]));
			}
			catch (NumberFormatException ignored)
			{
				// overslaan
			}
		}
		if (!items.isEmpty())
		{
			containers.put(BANK, items);
			bankFromSave = true;
		}
	}

	// ================================================================== icoon

	private static BufferedImage createIcon()
	{
		BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = img.createGraphics();
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g.setColor(new Color(140, 20, 20));
		g.fillOval(1, 1, 14, 14);
		g.setColor(new Color(230, 200, 60));
		g.setStroke(new BasicStroke(1.2f));
		g.drawOval(1, 1, 14, 14);
		g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 10));
		g.drawString("S", 5, 12);
		g.dispose();
		return img;
	}
}
