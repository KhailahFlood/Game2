
package Game2;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class GameGui2 extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextArea storyArea;
    private JTextField commandField;

    // Deep purple and icy blue theme
    private final Color background = new Color(15, 5, 32);
    private final Color deepPurple = new Color(32, 10, 65);
    private final Color panelPurple = new Color(43, 16, 82);
    private final Color brightPurple = new Color(125, 55, 255);
    private final Color lightBlue = new Color(145, 215, 255);
    private final Color paleBlue = new Color(205, 240, 255);
    private final Color pink = new Color(255, 105, 210);
    private final Color white = new Color(245, 240, 255);
    private final Color green = new Color(100, 255, 190);

    public GameGui2() {

        setTitle("SHAMAR'S WORLD | Text Adventure");
        setSize(1150, 780);
        setMinimumSize(new Dimension(850, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBackground(background);
        root.setBorder(
            BorderFactory.createEmptyBorder(16, 18, 16, 18)
        );

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout(15, 5));
        header.setBackground(deepPurple);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(brightPurple, 2),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JPanel branding = new JPanel();
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.setOpaque(false);

        JLabel logo = new JLabel("✦ SHAMAR'S WORLD ✦");
        logo.setForeground(lightBlue);
        logo.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel subtitle = new JLabel(
            "STREAMER LIFE  •  YOUTUBE ENERGY  •  MAGICAL ADVENTURE"
        );
        subtitle.setForeground(pink);
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 11));

        branding.add(logo);
        branding.add(Box.createVerticalStrut(5));
        branding.add(subtitle);

        JPanel livePanel = new JPanel();
        livePanel.setOpaque(false);
        livePanel.setLayout(new BoxLayout(livePanel, BoxLayout.Y_AXIS));

        JLabel live = new JLabel("  ● LIVE NOW  ");
        live.setOpaque(true);
        live.setBackground(new Color(180, 25, 75));
        live.setForeground(Color.WHITE);
        live.setFont(new Font("SansSerif", Font.BOLD, 15));
        live.setBorder(BorderFactory.createEmptyBorder(7, 10, 7, 10));
        live.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel viewers = new JLabel("★ CREATOR MODE ★");
        viewers.setForeground(lightBlue);
        viewers.setFont(new Font("SansSerif", Font.BOLD, 11));
        viewers.setAlignmentX(Component.RIGHT_ALIGNMENT);

        livePanel.add(live);
        livePanel.add(Box.createVerticalStrut(7));
        livePanel.add(viewers);

        header.add(branding, BorderLayout.CENTER);
        header.add(livePanel, BorderLayout.EAST);

        // ================= TOP STATUS STRIP =================

        JPanel status = new JPanel(new GridLayout(1, 3, 12, 0));
        status.setOpaque(false);

        status.add(makeStat("🎮  GAME MODE", "MAGICAL ADVENTURE", lightBlue));
        status.add(makeStat("▶  CREATOR STUDIO", "SHAMAR × MARCO", pink));
        status.add(makeStat("✦  YOUR MISSION", "EXPLORE THE WORLD", green));

        JPanel topArea = new JPanel(new BorderLayout(0, 12));
        topArea.setOpaque(false);
        topArea.add(header, BorderLayout.NORTH);
        topArea.add(status, BorderLayout.SOUTH);

        // ================= STORY SCREEN =================

        JPanel storyPanel = new JPanel(new BorderLayout(0, 10));
        storyPanel.setBackground(panelPurple);
        storyPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBlue, 2),
            BorderFactory.createEmptyBorder(14, 15, 14, 15)
        ));

        JPanel storyHeader = new JPanel(new BorderLayout());
        storyHeader.setOpaque(false);

        JLabel storyTitle = new JLabel("✧  YOUR ADVENTURE FEED");
        storyTitle.setForeground(lightBlue);
        storyTitle.setFont(new Font("SansSerif", Font.BOLD, 19));

        JLabel episode = new JLabel("EP. 01  |  THE BEGINNING");
        episode.setForeground(pink);
        episode.setFont(new Font("SansSerif", Font.BOLD, 11));

        storyHeader.add(storyTitle, BorderLayout.WEST);
        storyHeader.add(episode, BorderLayout.EAST);

        storyArea = new JTextArea();
        storyArea.setEditable(false);
        storyArea.setLineWrap(true);
        storyArea.setWrapStyleWord(true);
        storyArea.setBackground(background);
        storyArea.setForeground(paleBlue);
        storyArea.setCaretColor(lightBlue);
        storyArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        storyArea.setMargin(new Insets(18, 18, 18, 18));
        storyArea.setText(
            "╔══════════════════════════════════════════════╗\n"
            + "       ✦ WELCOME TO SHAMAR'S WORLD ✦\n"
            + "╚══════════════════════════════════════════════╝\n\n"
            + "Welcome, superstar! 💜\n\n"
            + "Your story is about to begin. Explore your world,\n"
            + "discover secret rooms, collect items, and see what\n"
            + "adventures are waiting for you.\n\n"
            + "✦ YOUR STARTER COMMANDS ✦\n\n"
            + "  look       - Explore your current room\n"
            + "  go north   - Travel in a direction\n"
            + "  take key   - Pick up an item\n"
            + "  i          - Check your inventory\n"
            + "  help       - View available commands\n\n"
            + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
            + "  YOUR WORLD. YOUR STORY. YOUR ERA. 🩵\n"
            + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
        );

        JScrollPane scrollPane = new JScrollPane(storyArea);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(brightPurple, 1)
        );
        scrollPane.getViewport().setBackground(background);
        scrollPane.getVerticalScrollBar().setBackground(deepPurple);

        storyPanel.add(storyHeader, BorderLayout.NORTH);
        storyPanel.add(scrollPane, BorderLayout.CENTER);

        // ================= SIDE PANELS =================

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(background);
        sidebar.setPreferredSize(new Dimension(245, 0));

        sidebar.add(makeFeaturePanel(
            "▶  YOUTUBE CORNER",
            "SHAMAR × MARCO",
            "New adventures. New memories.\nMain character energy only.",
            pink
        ));

        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(makeFeaturePanel(
            "🎥  STREAM SETUP",
            "CAMERAS: READY",
            "MICROPHONE: ON\nLIGHTS: PURPLE & BLUE\nVIBES: IMMACULATE",
            lightBlue
        ));

        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(makeFeaturePanel(
            "💎  ACHIEVEMENT WALL",
            "THE ADVENTURE BEGINS",
            "☆ Explore a room\n☆ Find a hidden item\n☆ Discover every corner",
            green
        ));

        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(makeFeaturePanel(
            "✦  YOUR AESTHETIC",
            "PURPLE ROYALTY",
            "Deep purple\nIcy blue\nNeon pink accents\nUnlimited main character energy",
            brightPurple
        ));

        // ================= COMMAND BAR =================

        JPanel commandPanel = new JPanel(new BorderLayout(12, 8));
        commandPanel.setBackground(deepPurple);
        commandPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(brightPurple, 2),
            BorderFactory.createEmptyBorder(13, 15, 13, 15)
        ));

        JLabel commandLabel = new JLabel("⌨  ENTER YOUR COMMAND");
        commandLabel.setForeground(lightBlue);
        commandLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        commandField = new JTextField();
        commandField.setBackground(background);
        commandField.setForeground(paleBlue);
        commandField.setCaretColor(lightBlue);
        commandField.setFont(new Font("Monospaced", Font.PLAIN, 16));
        commandField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBlue, 1),
            BorderFactory.createEmptyBorder(9, 10, 9, 10)
        ));

        JButton submitButton = new JButton("SUBMIT ✦");
        styleButton(submitButton, brightPurple, Color.WHITE);

        commandPanel.add(commandLabel, BorderLayout.NORTH);
        commandPanel.add(commandField, BorderLayout.CENTER);
        commandPanel.add(submitButton, BorderLayout.EAST);

        JLabel footer = new JLabel(
            "✦ SHAMAR'S WORLD  •  CREATED FOR THE MAIN CHARACTER  •  STAY ICONIC ✦",
            SwingConstants.CENTER
        );
        footer.setForeground(new Color(165, 120, 220));
        footer.setFont(new Font("SansSerif", Font.BOLD, 10));

        JPanel bottom = new JPanel(new BorderLayout(0, 8));
        bottom.setOpaque(false);
        bottom.add(commandPanel, BorderLayout.CENTER);
        bottom.add(footer, BorderLayout.SOUTH);

        // ================= MAIN LAYOUT =================

        JPanel center = new JPanel(new BorderLayout(14, 0));
        center.setOpaque(false);
        center.add(storyPanel, BorderLayout.CENTER);
        center.add(sidebar, BorderLayout.EAST);

        root.add(topArea, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);

        setContentPane(root);

        // Button and Enter both submit commands
        submitButton.addActionListener(e -> submitCommand());
        commandField.addActionListener(e -> submitCommand());
    }

    // Create a colorful status card
    private JPanel makeStat(String title, String value, Color accent) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(panelPurple);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(accent, 1),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JLabel heading = new JLabel(title);
        heading.setForeground(accent);
        heading.setFont(new Font("SansSerif", Font.BOLD, 11));

        JLabel detail = new JLabel(value);
        detail.setForeground(white);
        detail.setFont(new Font("SansSerif", Font.BOLD, 13));

        panel.add(heading);
        panel.add(Box.createVerticalStrut(5));
        panel.add(detail);

        return panel;
    }

    // Create decorative sidebar cards
    private JPanel makeFeaturePanel(
        String title, String subtitle, String details, Color accent
    ) {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(panelPurple);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(accent, 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        JLabel heading = new JLabel(title);
        heading.setForeground(accent);
        heading.setFont(new Font("SansSerif", Font.BOLD, 13));

        JLabel subheading = new JLabel("<html><b>" + subtitle + "</b></html>");
        subheading.setForeground(white);
        subheading.setFont(new Font("SansSerif", Font.BOLD, 12));

        JTextArea detail = new JTextArea(details);
        detail.setEditable(false);
        detail.setFocusable(false);
        detail.setOpaque(false);
        detail.setForeground(lightBlue);
        detail.setFont(new Font("SansSerif", Font.PLAIN, 12));
        detail.setLineWrap(true);
        detail.setWrapStyleWord(true);

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.add(heading);
        top.add(Box.createVerticalStrut(7));
        top.add(subheading);

        panel.add(top, BorderLayout.NORTH);
        panel.add(detail, BorderLayout.CENTER);

        return panel;
    }

    // Style the Submit button
    private void styleButton(
        JButton button, Color backgroundColor, Color foregroundColor
    ) {
        button.setBackground(backgroundColor);
        button.setForeground(foregroundColor);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBlue, 1),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));
        button.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }

    // Display text in the adventure feed
    public void displayText(String text) {
        storyArea.append("\n" + text + "\n");
        storyArea.setCaretPosition(storyArea.getDocument().getLength());
    }

    // Retrieve the current command
    public String getCommand() {
        return commandField.getText().trim();
    }

    // Clear the command input
    public void clearCommand() {
        commandField.setText("");
    }

    // Placeholder command handling
    private void submitCommand() {
        String command = getCommand().toLowerCase();

        if (command.isEmpty()) {
            return;
        }

        displayText("╭─── ✦ YOUR COMMAND ✦ ───╮");
        displayText("  > " + command);
        displayText("╰────────────────────────╯");

        clearCommand();

        switch (command) {
            case "look":
                displayText(
                    "🩵 You look around and take in your surroundings."
                );
                break;

            case "north":
            case "go north":
                displayText(
                    "✦ You head north. A new part of your story awaits!"
                );
                break;

            case "take key":
                displayText(
                    "💎 You picked up the key. It might unlock a secret!"
                );
                break;

            case "help":
                displayText(
                    "✦ COMMAND GUIDE ✦\n"
                    + "look, north, south, east, west, up, down,\n"
                    + "go [direction], take [item], i, help, exit"
                );
                break;

            case "i":
                displayText("💎 Your inventory is waiting to be explored.");
                break;

            case "exit":
                displayText("Thanks for playing! Stay iconic. 💜");
                break;

            default:
                displayText(
                    "That command isn't recognized yet. Type 'help' for ideas."
                );
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameGui2 gui = new GameGui2();
            gui.setVisible(true);
        });
    }
}
 