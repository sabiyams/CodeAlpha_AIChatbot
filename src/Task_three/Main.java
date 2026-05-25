package Task_three;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    // GUI Components
    JTextArea  chatArea;
    JTextField inputField;
    JButton    sendButton;
    Bot        bot;

    public Main() {
        bot = new Bot();

        // ── Window settings ────────────────────────
        setTitle("🤖 JavaBot - AI Chatbot");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ── TOP: Title ─────────────────────────────
        JLabel titleLabel = new JLabel("🤖 JavaBot", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(52, 73, 94));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setPreferredSize(new Dimension(500, 50));
        add(titleLabel, BorderLayout.NORTH);

        // ── CENTER: Chat Area ──────────────────────
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setBackground(new Color(236, 240, 241));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        // ── BOTTOM: Input + Button ─────────────────
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(52, 73, 94));
        bottomPanel.setPreferredSize(new Dimension(500, 55));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setMargin(new Insets(5, 10, 5, 10));

        sendButton = new JButton("Send");
        sendButton.setBackground(new Color(46, 204, 113));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFont(new Font("Arial", Font.BOLD, 13));
        sendButton.setFocusPainted(false);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        // ── Welcome message ────────────────────────
        chatArea.append("🤖 JavaBot: Hello! I am JavaBot 😊 Type 'help' to see what I can do!\n\n");

        // ── Send button click ──────────────────────
        sendButton.addActionListener(e -> sendMessage());

        // ── Enter key press ────────────────────────
        inputField.addActionListener(e -> sendMessage());

        setVisible(true);
    }

    public void sendMessage() {
        String userText = inputField.getText().trim();
        if (userText.isEmpty()) return;

        chatArea.append("You    : " + userText + "\n");
        String response = bot.getResponse(userText);
        chatArea.append("🤖 Bot : " + response + "\n\n");

        inputField.setText("");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());

        // exit after bye
        if (userText.equalsIgnoreCase("bye") ||
            userText.equalsIgnoreCase("goodbye") ||
            userText.equalsIgnoreCase("exit")) {
            Timer timer = new Timer(1500, e -> System.exit(0));
            timer.setRepeats(false);
            timer.start();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}