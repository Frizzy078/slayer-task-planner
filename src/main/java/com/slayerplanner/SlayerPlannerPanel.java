package com.slayerplanner;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import net.runelite.client.ui.ColorScheme;
import net.runelite.client.ui.PluginPanel;

/** Zijpaneel: task-keuze, opties en het advies. */
class SlayerPlannerPanel extends PluginPanel
{
	private static final String AUTO = "Automatisch (huidige task)";
	private static final String[] STYLES = {"Stijl: automatisch", "Melee", "Ranged", "Magic"};

	private static final String GOLD = "#ffb000";
	private static final String GREEN = "#5fd35f";
	private static final String RED = "#ff6b6b";
	private static final String GREY = "#a0a0a0";

	private final SlayerPlannerPlugin plugin;
	private final JComboBox<String> taskBox;
	private final JComboBox<String> styleBox;
	private final JCheckBox kourendBox;
	private final JCheckBox cannonBox;
	private final JLabel output = new JLabel();

	SlayerPlannerPanel(SlayerPlannerPlugin plugin, SlayerPlannerConfig config)
	{
		this.plugin = plugin;
		setLayout(new BorderLayout(0, 8));
		setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

		List<String> names = new ArrayList<>();
		names.add(AUTO);
		for (TaskInfo t : TaskData.all())
		{
			names.add(t.getName());
		}
		names.subList(1, names.size()).sort(String.CASE_INSENSITIVE_ORDER);
		taskBox = new JComboBox<>(names.toArray(new String[0]));
		taskBox.setToolTipText("Kies een andere task om vooruit te plannen");
		taskBox.addActionListener(e ->
		{
			String sel = (String) taskBox.getSelectedItem();
			plugin.setManualTask(AUTO.equals(sel) ? null : sel);
		});

		styleBox = new JComboBox<>(STYLES);
		styleBox.addActionListener(e ->
		{
			int i = styleBox.getSelectedIndex();
			plugin.setManualStyle(i <= 0 ? null : Style.values()[i - 1]);
		});

		kourendBox = new JCheckBox("Liefst in Kourend (Catacombs)", config.preferKourend());
		kourendBox.addActionListener(e -> plugin.setOption("preferKourend", kourendBox.isSelected()));
		cannonBox = new JCheckBox("Cannon gebruiken", config.useCannon());
		cannonBox.addActionListener(e -> plugin.setOption("useCannon", cannonBox.isSelected()));

		JButton refresh = new JButton("Ververs");
		refresh.addActionListener(e -> plugin.refresh());

		JPanel controls = new JPanel(new GridLayout(0, 1, 0, 4));
		controls.setBackground(ColorScheme.DARK_GRAY_COLOR);
		controls.add(taskBox);
		controls.add(styleBox);
		controls.add(kourendBox);
		controls.add(cannonBox);
		controls.add(refresh);

		JPanel body = new JPanel();
		body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
		body.setBackground(ColorScheme.DARK_GRAY_COLOR);
		output.setVerticalAlignment(JLabel.TOP);
		body.add(output);

		add(controls, BorderLayout.NORTH);
		add(body, BorderLayout.CENTER);
		showMessage("Log in om je slayer task te zien.");
	}

	void showMessage(String msg)
	{
		output.setText(html("<p style='color:" + GREY + "'>" + esc(msg) + "</p>"));
		revalidate();
		repaint();
	}

	void showAdvice(Advice a, boolean auto)
	{
		StringBuilder h = new StringBuilder();

		// ---- kop
		h.append("<h2 style='color:").append(GOLD).append(";margin:0'>").append(esc(a.taskName));
		if (a.amount > 0)
		{
			h.append(" <span style='color:white'>x").append(a.amount).append("</span>");
		}
		h.append("</h2>");
		if (!auto)
		{
			h.append("<div style='color:").append(GREY).append("'>Zelf gekozen task (vooruit plannen)</div>");
		}
		if (a.konarArea != null && !a.konarArea.isEmpty())
		{
			h.append("<div>Konar: <b>").append(esc(a.konarArea)).append("</b></div>");
		}
		h.append("<div>Stijl: <b>").append(a.style.getLabel()).append("</b> <span style='color:").append(GREY)
			.append("'>(").append(esc(a.styleReason)).append(")</span></div>");
		if (a.prayer != null)
		{
			h.append("<div>Prayer: <b>").append(esc(a.prayer)).append("</b></div>");
		}

		// ---- waarschuwingen
		if (!a.warnings.isEmpty())
		{
			h.append("<br>");
			for (String w : a.warnings)
			{
				h.append("<div style='color:").append(RED).append("'>&#9888; ").append(esc(w)).append("</div>");
			}
		}

		// ---- aanvalstype
		if (a.attackAdvice != null)
		{
			section(h, "Attack style");
			h.append("<div>").append(esc(a.attackAdvice)).append("</div>");
		}

		// ---- locatie
		section(h, "Waar");
		if (a.locations.isEmpty())
		{
			h.append("<div style='color:").append(GREY).append("'>Geen locaties bekend; zie de OSRS Wiki.</div>");
		}
		boolean first = true;
		for (Advice.LocationPick lp : a.locations)
		{
			Location l = lp.location;
			h.append("<div style='margin-top:4px'>").append(first ? "<b>&#9733; " : "&#8226; ").append(esc(l.getName()));
			if (first)
			{
				h.append("</b>");
			}
			List<String> tags = new ArrayList<>();
			if (l.isKourend())
			{
				tags.add("Kourend");
			}
			if (l.isMulti())
			{
				tags.add("multi");
			}
			if (l.isCannon())
			{
				tags.add("cannon");
			}
			if (!tags.isEmpty())
			{
				h.append(" <span style='color:").append(GREY).append("'>[").append(String.join(", ", tags)).append("]</span>");
			}
			h.append("</div>");
			if (first)
			{
				if (l.getNote() != null)
				{
					h.append("<div style='color:").append(GREY).append("'>").append(esc(l.getNote())).append("</div>");
				}
				if (l.getTeleport() != null)
				{
					h.append("<div>Teleport: ").append(esc(l.getTeleport())).append("</div>");
				}
				if (lp.teleportItem != null)
				{
					h.append("<div style='color:").append(GREEN).append("'>Je hebt: ").append(esc(lp.teleportItem)).append("</div>");
				}
			}
			first = false;
		}

		// ---- gear
		section(h, "Gear (" + a.style.getLabel() + ")");
		h.append("<table cellpadding='1' cellspacing='0'>");
		for (Advice.GearPick g : a.gear)
		{
			h.append("<tr><td valign='top' style='color:").append(GREY).append("'>").append(g.slot.getLabel())
				.append("</td><td>");
			if (g.item != null)
			{
				h.append("<span style='color:").append(GREEN).append("'>").append(esc(g.item)).append("</span>");
			}
			else if (g.missingRequired)
			{
				h.append("<span style='color:").append(RED).append("'>mist: ").append(esc(g.suggestion)).append("</span>");
			}
			else if (g.suggestion != null)
			{
				h.append("<span style='color:").append(GREY).append("'>– (").append(esc(g.suggestion)).append(")</span>");
			}
			else
			{
				h.append("<span style='color:").append(GREY).append("'>–</span>");
			}
			if (g.note != null)
			{
				h.append("<br><span style='color:").append(GREY).append("'>").append(esc(g.note)).append("</span>");
			}
			h.append("</td></tr>");
		}
		h.append("</table>");

		// ---- inventaris
		section(h, "Inventaris");
		for (Advice.SupplyPick s : a.supplies)
		{
			h.append("<div style='margin-top:2px'>");
			String amount = s.amount > 1 ? s.amount + "x " : "";
			if (s.item != null)
			{
				h.append("<span style='color:").append(GREEN).append("'>").append(amount).append(esc(s.item)).append("</span>");
				if (s.amount > 1 && s.have < s.amount)
				{
					h.append(" <span style='color:").append(RED).append("'>(je hebt ").append(s.have).append(")</span>");
				}
			}
			else
			{
				h.append("<span style='color:").append(s.required ? RED : GREY).append("'>").append(amount)
					.append(esc(s.label)).append("</span>");
			}
			if (s.note != null)
			{
				h.append("<br><span style='color:").append(GREY).append("'>").append(esc(s.note)).append("</span>");
			}
			h.append("</div>");
		}

		// ---- tips
		if (!a.tips.isEmpty())
		{
			section(h, "Tips");
			for (String t : a.tips)
			{
				h.append("<div>&#8226; ").append(esc(t)).append("</div>");
			}
		}

		output.setText(html(h.toString()));
		revalidate();
		repaint();
	}

	private static void section(StringBuilder h, String title)
	{
		h.append("<h3 style='color:").append(GOLD).append(";margin-top:10px;margin-bottom:2px'>")
			.append(esc(title)).append("</h3>");
	}

	private static String html(String body)
	{
		return "<html><body style='width:185px;color:#dcdcdc'>" + body + "</body></html>";
	}

	private static String esc(String s)
	{
		if (s == null)
		{
			return "";
		}
		return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}
}
