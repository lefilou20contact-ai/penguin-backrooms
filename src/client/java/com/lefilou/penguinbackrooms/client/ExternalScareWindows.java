package com.lefilou.penguinbackrooms.client;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public final class ExternalScareWindows {
	private static final int DURATION_MS = 1500;

	public static void trigger() {
		if (GraphicsEnvironment.isHeadless()) {
			return;
		}
		try {
			GraphicsEnvironment environment = GraphicsEnvironment.getLocalGraphicsEnvironment();
			GraphicsDevice main = environment.getDefaultScreenDevice();
			for (GraphicsDevice device : environment.getScreenDevices()) {
				if (device.equals(main)) {
					continue;
				}
				SwingUtilities.invokeLater(() -> scare(device));
			}
		} catch (Throwable t) {
			com.lefilou.penguinbackrooms.PenguinBackrooms.LOGGER.debug("Scare ecran impossible", t);
		}
	}

	private static void scare(GraphicsDevice device) {
		try {
			JDialog dialog = new JDialog();
			dialog.setUndecorated(true);
			dialog.setAlwaysOnTop(true);
			dialog.setBackground(Color.BLACK);
			dialog.setContentPane(new ScarePanel());
			dialog.setBounds(device.getDefaultConfiguration().getBounds());
			try {
				device.setFullScreenWindow(dialog);
			} catch (Throwable ignored) {
				dialog.setVisible(true);
			}
			Timer timer = new Timer(DURATION_MS, e -> {
				try {
					device.setFullScreenWindow(null);
				} catch (Throwable ignored) {
					// plein écran déjà libéré
				}
				dialog.dispose();
			});
			timer.setRepeats(false);
			timer.start();
		} catch (Throwable t) {
			com.lefilou.penguinbackrooms.PenguinBackrooms.LOGGER.debug("Scare par écran impossible", t);
		}
	}

	private static final class ScarePanel extends JPanel {
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			drawPenguin((Graphics2D) g, getWidth(), getHeight());
		}
	}

	private static void drawPenguin(Graphics2D g, int width, int height) {
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, width, height);

		double cx = width / 2.0;
		double cy = height / 2.0;
		double radius = Math.min(width, height) * 0.32;

		g.setColor(new Color(6, 6, 10));
		g.fill(new Ellipse2D.Double(cx - radius, cy - radius * 1.25, radius * 2, radius * 2.5));

		g.setColor(new Color(235, 235, 235));
		g.fill(new Ellipse2D.Double(cx - radius * 0.62, cy - radius * 0.35, radius * 1.24, radius * 1.15));

		g.setColor(Color.WHITE);
		double eyeRadius = radius * 0.22;
		g.fill(new Ellipse2D.Double(cx - radius * 0.42 - eyeRadius, cy - radius * 0.62, eyeRadius * 2, eyeRadius * 2));
		g.fill(new Ellipse2D.Double(cx + radius * 0.42 - eyeRadius, cy - radius * 0.62, eyeRadius * 2, eyeRadius * 2));

		g.setColor(new Color(200, 30, 30));
		g.fill(new Ellipse2D.Double(cx - radius * 0.42 - eyeRadius * 0.45, cy - radius * 0.62, eyeRadius * 0.9, eyeRadius * 0.9));
		g.fill(new Ellipse2D.Double(cx + radius * 0.42 - eyeRadius * 0.45, cy - radius * 0.62, eyeRadius * 0.9, eyeRadius * 0.9));

		g.setColor(new Color(214, 168, 46));
		g.fill(new Ellipse2D.Double(cx - radius * 0.16, cy - radius * 0.32, radius * 0.32, radius * 0.22));
	}
}
