package Game2;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.function.Consumer;

public class GameGui2 extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextArea storyArea;
    private JTextField commandField;

    private Consumer<String> commandHandler;

    // Purple and blue theme
    private final Color background = new Color(15, 5, 32);
    private final Color deepPurple = new Color(32, 10, 65);
    private final Color panelPurple = new Color(43, 16, 82);
    private final Color brightPurple = new Color(125, 55, 255);
    private final Color lightBlue = new Color(145, 215, 255);
    private final Color paleBlue = new Color(205, 240, 255);
    private final Color pink = new Color(255, 105, 210);
    private final Color white = new Color(245, 240, 255);

    public GameGui2() {

        setTitle("SHAMAR'S WORLD | Text Adventure");
        setSize(1150, 780);
        setMinimumSize(new Dimension(850, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBackground(background);
        root.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(deepPurple);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(brightPurple, 2),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        JLabel logo = new JLabel("✦ SHAMAR'S WORLD ✦");
        logo.setForeground(lightBlue);
        logo.setFont(new Font("SansSerif", Font.BOLD, 30));

        JLabel subtitle = new JLabel(
            "STREAMER LIFE  •  YOUTUBE ENERGY  •  MAGICAL ADVENTURE"
        );
        subtitle.setForeground(pink);
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 11));

        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));
        branding.add(logo);
        branding.add(Box.createVerticalStrut(5));
        branding.add(subtitle);

        JLabel live = new JLabel("● LIVE NOW");
        live.setForeground(Color.WHITE);
        live.setOpaque(true);
        live.setBackground(new Color(180, 25, 75));
        live.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        header.add(branding, BorderLayout.CENTER);
        header.add(live, BorderLayout.EAST);

        // STORY PANEL
        JPanel storyPanel = new JPanel(new BorderLayout(0, 10));
        storyPanel.setBackground(panelPurple);
        storyPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(lightBlue, 2),
            BorderFactory.createEmptyBorder(14, 15, 14, 15)
        ));

        JLabel storyTitle = new JLabel("✧ YOUR ADVENTURE FEED");
        storyTitle.setForeground(lightBlue);
        storyTitle.setFont(new Font("SansSerif", Font.BOLD, 19));

        storyArea = new JTextArea();
        storyArea.setEditable(false);
        storyArea.setLineWrap(true);
        storyArea.setWrapStyleWord(true);
        storyArea.setBackground(background);
        storyArea.setForeground(paleBlue);
        storyArea.setCaretColor(lightBlue);
        storyArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        storyArea.setMargin(new Insets(18, 18, 18, 18));

        JScrollPane scrollPane = new JScrollPane(storyArea);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(brightPurple, 1)
        );

        storyPanel.add(storyTitle, BorderLayout.NORTH);
        storyPanel.add(scrollPane, BorderLayout.CENTER);

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(background);
        sidebar.setPreferredSize(new Dimension(230, 0));

        sidebar.add(makePanel(
            "▶ YOUTUBE CORNER",
            "SHAMAR × MARCO",
            "New adventures.\nNew memories.\nMain character energy!",
            pink
        ));

        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(makePanel(
            "🎥 STREAM SETUP",
            "CAMERAS: READY",
            "MICROPHONE: ON\nLIGHTS: PURPLE & BLUE",
            lightBlue
        ));

        sidebar.add(Box.createVerticalStrut(12));

        sidebar.add(makePanel(
            "💎 ACHIEVEMENTS",
            "THE ADVENTURE BEGINS",
            "☆ Explore a room\n☆ Find an item\n☆ Discover secrets",
            brightPurple
        ));

        // COMMAND PANEL
        JPanel commandPanel = new JPanel(new BorderLayout(12, 8));
        commandPanel.setBackground(deepPurple);
        commandPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(brightPurple, 2),
            BorderFactory.createEmptyBorder(13, 15, 13, 15)
        ));

        JLabel commandLabel = new JLabel("⌨ ENTER YOUR COMMAND");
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
        submitButton.setBackground(brightPurple);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        submitButton.setFocusPainted(false);

        commandPanel.add(commandLabel, BorderLayout.NORTH);
        commandPanel.add(commandField, BorderLayout.CENTER);
        commandPanel.add(submitButton, BorderLayout.EAST);

        // FOOTER
        JLabel footer = new JLabel(
            "✦ SHAMAR'S WORLD • YOUR WORLD. YOUR STORY. YOUR ERA. ✦",
            SwingConstants.CENTER
        );

        footer.setForeground(new Color(165, 120, 220));
        footer.setFont(new Font("SansSerif", Font.BOLD, 10));

        JPanel bottom = new JPanel(new BorderLayout(0, 8));
        bottom.setOpaque(false);
        bottom.add(commandPanel, BorderLayout.CENTER);
        bottom.add(footer, BorderLayout.SOUTH);

        // MAIN LAYOUT
        JPanel center = new JPanel(new BorderLayout(14, 0));
        center.setOpaque(false);
        center.add(storyPanel, BorderLayout.CENTER);
        center.add(sidebar, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);
        root.add(center, BorderLayout.CENTER);
        root.add(bottom, BorderLayout.SOUTH);

        setContentPane(root);

        // Connect button and Enter key
        submitButton.addActionListener(e -> submitCommand());
        commandField.addActionListener(e -> submitCommand());
    }

    // Create sidebar panels
    private JPanel makePanel(
        String title,
        String subtitle,
        String details,
        Color accent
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

        JLabel subheading = new JLabel(subtitle);
        subheading.setForeground(white);
        subheading.setFont(new Font("SansSerif", Font.BOLD, 12));

        JTextArea detail = new JTextArea(details);
        detail.setEditable(false);
        detail.setOpaque(false);
        detail.setForeground(lightBlue);
        detail.setFont(new Font("SansSerif", Font.PLAIN, 12));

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

    // Connect the GUI to Game2
    public void setCommandHandler(Consumer<String> handler) {
        commandHandler = handler;
    }

    // Display messages
    public void displayText(String text) {

        storyArea.append(text + "\n");

        storyArea.setCaretPosition(
            storyArea.getDocument().getLength()
        );
    }

    // Submit commands to Game2
    private void submitCommand() {

        String command = commandField.getText().trim();

        if (command.isEmpty()) {
            return;
        }

        displayText("> " + command);

        commandField.setText("");

        if (commandHandler != null) {
            commandHandler.accept(command);
        }
    }
    public static void main(String[] args) {
        Game2.main(args);
    }
}
 