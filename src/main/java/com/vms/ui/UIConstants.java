package com.vms.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.Border;

/**
 * UIConstants - Centralized UI styling constants and helper methods.
 * 
 * This class provides consistent colors, fonts, and styled components
 * across the entire application to maintain a professional appearance.
 */
public class UIConstants {

    // ==================== Color Palette ====================
    public static final Color PRIMARY_DARK = new Color(44, 62, 80);      // Dark navy sidebar
    public static final Color PRIMARY_DARKER = new Color(33, 47, 61);    // Darker shade
    public static final Color PRIMARY_BLUE = new Color(52, 152, 219);    // Accent blue
    public static final Color PRIMARY_LIGHT_BLUE = new Color(41, 128, 185); // Slightly darker blue
    public static final Color ACCENT_GREEN = new Color(39, 174, 96);     // Success green
    public static final Color ACCENT_ORANGE = new Color(243, 156, 18);   // Warning orange
    public static final Color ACCENT_RED = new Color(231, 76, 60);       // Danger red
    public static final Color ACCENT_PURPLE = new Color(142, 68, 173);   // Purple accent

    // Aliases for panel compatibility
    public static final Color PRIMARY = PRIMARY_BLUE;
    public static final Color PRIMARY_LIGHT = new Color(225, 238, 248);
    public static final Color SUCCESS = ACCENT_GREEN;
    public static final Color WARNING = ACCENT_ORANGE;
    public static final Color DANGER = ACCENT_RED;
    public static final Color ACCENT = ACCENT_PURPLE;
    public static final Color BG_MAIN = new Color(245, 246, 250);       // Main background tint

    public static final Color BG_LIGHT = new Color(245, 246, 250);       // Light background
    public static final Color BG_WHITE = Color.WHITE;                     // Card background
    public static final Color BG_CARD = new Color(255, 255, 255);        // Card panels

    public static final Color TEXT_PRIMARY = new Color(44, 62, 80);       // Primary text
    public static final Color TEXT_SECONDARY = new Color(127, 140, 141);  // Secondary text
    public static final Color TEXT_WHITE = Color.WHITE;                    // White text
    public static final Color TEXT_LIGHT = new Color(189, 195, 199);      // Light gray text

    public static final Color SIDEBAR_BG = new Color(44, 62, 80);        // Sidebar background
    public static final Color SIDEBAR_HOVER = new Color(52, 73, 94);     // Sidebar hover
    public static final Color SIDEBAR_ACTIVE = new Color(52, 152, 219);  // Active menu item

    public static final Color TABLE_HEADER_BG = new Color(44, 62, 80);   // Table header
    public static final Color TABLE_ALT_ROW = new Color(245, 248, 250);  // Alternating row
    public static final Color TABLE_BORDER = new Color(220, 220, 220);   // Table border

    public static final Color BORDER_LIGHT = new Color(220, 225, 230);   // Light border

    // ==================== Fonts ====================
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_TABLE_HEADER = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_TABLE_BODY = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_MENU = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font FONT_STAT_NUMBER = new Font("Segoe UI", Font.BOLD, 32);
    public static final Font FONT_STAT_LABEL = new Font("Segoe UI", Font.PLAIN, 13);

    // ==================== Dimensions ====================
    public static final int SIDEBAR_WIDTH = 220;
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 720;

    // ==================== Styled Component Factory Methods ====================

    /**
     * Creates a styled primary button (blue).
     */
    public static JButton createPrimaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(FONT_BUTTON);
        button.setBackground(PRIMARY_BLUE);
        button.setForeground(TEXT_WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 36));
        button.setOpaque(true);
        return button;
    }

    /**
     * Creates a styled success button (green).
     */
    public static JButton createSuccessButton(String text) {
        JButton button = new JButton(text);
        button.setFont(FONT_BUTTON);
        button.setBackground(ACCENT_GREEN);
        button.setForeground(TEXT_WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 36));
        button.setOpaque(true);
        return button;
    }

    /**
     * Creates a styled danger button (red).
     */
    public static JButton createDangerButton(String text) {
        JButton button = new JButton(text);
        button.setFont(FONT_BUTTON);
        button.setBackground(ACCENT_RED);
        button.setForeground(TEXT_WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 36));
        button.setOpaque(true);
        return button;
    }

    /**
     * Creates a styled secondary button (gray/outline).
     */
    public static JButton createSecondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(FONT_BUTTON);
        button.setBackground(BG_WHITE);
        button.setForeground(TEXT_PRIMARY);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(130, 36));
        button.setOpaque(true);
        return button;
    }

    /**
     * Creates a styled text field with consistent appearance.
     */
    public static JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(FONT_BODY);
        field.setPreferredSize(new Dimension(250, 35));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }

    /**
     * Creates a styled label.
     */
    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_BODY);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    /**
     * Creates a styled heading label.
     */
    public static JLabel createHeadingLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_SUBTITLE);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    /**
     * Creates a consistent card border with padding and rounded edges.
     */
    public static Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
    }

    /**
     * Creates a card panel with white background and border.
     */
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_WHITE);
        panel.setBorder(createCardBorder());
        return panel;
    }

    /**
     * Creates a stat card panel for displaying dashboard statistics.
     * 
     * @param title the stat title
     * @param value the stat value
     * @param color the accent color for the stat
     * @return a styled JPanel
     */
    public static JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Draw colored left border strip
                g2d.setColor(color);
                g2d.fillRoundRect(0, 0, 5, getHeight(), 3, 3);
            }
        };
        card.setLayout(new java.awt.BorderLayout());
        card.setBackground(BG_WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_LIGHT, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        card.setPreferredSize(new Dimension(220, 120));

        JPanel textPanel = new JPanel(new java.awt.BorderLayout(0, 5));
        textPanel.setBackground(BG_WHITE);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(FONT_STAT_NUMBER);
        valueLabel.setForeground(color);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_STAT_LABEL);
        titleLabel.setForeground(TEXT_SECONDARY);

        textPanel.add(valueLabel, java.awt.BorderLayout.CENTER);
        textPanel.add(titleLabel, java.awt.BorderLayout.SOUTH);

        card.add(textPanel, java.awt.BorderLayout.CENTER);

        return card;
    }

    /**
     * Creates a gradient panel for decorative backgrounds.
     */
    public static JPanel createGradientPanel(Color startColor, Color endColor) {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                GradientPaint gradient = new GradientPaint(0, 0, startColor, getWidth(), getHeight(), endColor);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }
}
