
import java.awt.*;
import javax.swing.*;
import javax.swing.text.*;
 
public class ChatBotGUI extends JFrame {
 
    private JTextPane chatArea;
    private StyledDocument doc;
    private JTextField inputField;
    private JButton sendButton;
    private JButton trainButton;
 
    private ChatBot bot = new ChatBot();
 
    private static final Color BG_COLOR = new Color(236, 240, 245);
    private static final Color HEADER_COLOR = new Color(45, 62, 80);
    private static final Color USER_COLOR = new Color(46, 134, 222);
    private static final Color BOT_COLOR = new Color(39, 174, 96);
    private static final Color SEND_COLOR = new Color(46, 134, 222);
    private static final Color TRAIN_COLOR = new Color(155, 89, 182);
    private static final Font FONT = new Font("Segoe UI", Font.PLAIN, 14);
 
    public ChatBotGUI() {
 
        setTitle("Java Chatbot");
        setSize(520, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_COLOR);
 
        add(buildHeader(), BorderLayout.NORTH);
        add(buildChatArea(), BorderLayout.CENTER);
        add(buildInputPanel(), BorderLayout.SOUTH);
 
        appendMessage("Bot", "Hello! Ask me anything, or click 'Teach Bot' to train me a new answer.", BOT_COLOR);
 
        setVisible(true);
    }
 
    private JPanel buildHeader() {
 
        JPanel header = new JPanel();
        header.setBackground(HEADER_COLOR);
        header.setPreferredSize(new Dimension(getWidth(), 60));
        header.setLayout(new BorderLayout());
 
        JLabel title = new JLabel("  Chat Assistant");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
 
        header.add(title, BorderLayout.WEST);
        header.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
 
        return header;
    }
 
    private JScrollPane buildChatArea() {
 
        chatArea = new JTextPane();
        chatArea.setEditable(false);
        chatArea.setFont(FONT);
        chatArea.setBackground(BG_COLOR);
        chatArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        doc = chatArea.getStyledDocument();
 
        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
 
        return scrollPane;
    }
 
    private JPanel buildInputPanel() {
 
        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.setBackground(BG_COLOR);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
 
        inputField = new JTextField();
        inputField.setFont(FONT);
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
 
        sendButton = makeButton("Send", SEND_COLOR);
        trainButton = makeButton("Teach Bot", TRAIN_COLOR);
 
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.add(sendButton);
        buttonPanel.add(trainButton);
 
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);
 
        sendButton.addActionListener(e -> handleUserMessage());
        inputField.addActionListener(e -> handleUserMessage());
        trainButton.addActionListener(e -> handleTraining());
 
        return bottomPanel;
    }
 
    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
 
    private void handleUserMessage() {
 
        String message = inputField.getText().trim();
        if (message.isEmpty()) {
            return;
        }
 
        appendMessage("You", message, USER_COLOR);
        inputField.setText("");
 
        String response = bot.getResponse(message);
        appendMessage("Bot", response, BOT_COLOR);
    }
 
    private void handleTraining() {
 
        JTextField questionField = new JTextField();
        JTextField answerField = new JTextField();
 
        Object[] fields = {
                "Question:", questionField,
                "Answer:", answerField
        };
 
        int choice = JOptionPane.showConfirmDialog(
                null, fields, "Teach the Bot a New Answer", JOptionPane.OK_CANCEL_OPTION);
 
        if (choice == JOptionPane.OK_OPTION) {
 
            String question = questionField.getText().trim();
            String answer = answerField.getText().trim();
 
            if (!question.isEmpty() && !answer.isEmpty()) {
                bot.trainNewFAQ(question, answer);
                appendMessage("Bot", "Thanks! I have learned how to answer: \"" + question + "\"", BOT_COLOR);
            }
        }
    }
 
    private void appendMessage(String sender, String message, Color color) {
 
        try {
            Style nameStyle = chatArea.addStyle("nameStyle", null);
            StyleConstants.setForeground(nameStyle, color);
            StyleConstants.setBold(nameStyle, true);
            StyleConstants.setFontSize(nameStyle, 14);
 
            Style textStyle = chatArea.addStyle("textStyle", null);
            StyleConstants.setForeground(textStyle, Color.DARK_GRAY);
            StyleConstants.setFontSize(textStyle, 14);
 
            doc.insertString(doc.getLength(), sender + "\n", nameStyle);
            doc.insertString(doc.getLength(), message + "\n\n", textStyle);
 
            chatArea.setCaretPosition(doc.getLength());
 
        } catch (BadLocationException e) {
            System.out.println("Error displaying message");
        }
    }
}
 