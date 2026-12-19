package com.slayerplanner;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import javax.inject.Inject;
import net.runelite.api.widgets.WidgetItem;
import net.runelite.client.ui.overlay.WidgetItemOverlay;

/** Kader om de aangeraden gear en items in je bank. */
public class BankHighlightOverlay extends WidgetItemOverlay
{
	private final SlayerPlannerPlugin plugin;
	private final SlayerPlannerConfig config;

	@Inject
	BankHighlightOverlay(SlayerPlannerPlugin plugin, SlayerPlannerConfig config)
	{
		this.plugin = plugin;
		this.config = config;
		showOnBank();
	}

	@Override
	public void renderItemOverlay(Graphics2D graphics, int itemId, WidgetItem widgetItem)
	{
		if (!config.highlightBank() || !plugin.getHighlightIds().contains(itemId))
		{
			return;
		}
		Rectangle b = widgetItem.getCanvasBounds();
		Color c = config.highlightColor();
		graphics.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), Math.min(60, c.getAlpha())));
		graphics.fill(b);
		graphics.setColor(c);
		graphics.setStroke(new BasicStroke(2));
		graphics.drawRect(b.x, b.y, b.width - 1, b.height - 1);
	}
}
