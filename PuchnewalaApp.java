
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class PuchnewalaApp extends JFrame {

    JTextArea chat;
    JTextField message;
    JButton send, clear;

    Map<String, String> answers = new HashMap<>();

    PuchnewalaApp() {

        setTitle("Puchnewala App - Your Study Assistant");
        setSize(550, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // App heading
        JLabel heading = new JLabel("PUCHNEWALA APP");
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(new Color(100, 65, 160));
        heading.setHorizontalAlignment(JLabel.CENTER);

        JLabel subHeading = new JLabel("Your Personal Study Assistant");
        subHeading.setHorizontalAlignment(JLabel.CENTER);
        subHeading.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel header = new JPanel(new GridLayout(2, 1));
        header.add(heading);
        header.add(subHeading);

        // Chat window
        chat = new JTextArea();
        chat.setEditable(false);
        chat.setLineWrap(true);
        chat.setWrapStyleWord(true);
        chat.setFont(new Font("Arial", Font.PLAIN, 15));
        chat.setBackground(new Color(248, 246, 255));
        chat.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(chat);

        // Input field
        message = new JTextField();
        message.setFont(new Font("Arial", Font.PLAIN, 15));

        send = new JButton("Send");
        clear = new JButton("Clear Chat");

        send.setBackground(new Color(120, 85, 180));
        send.setForeground(Color.WHITE);
        send.setFocusPainted(false);

        // Bottom panel
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(message, BorderLayout.CENTER);
        inputPanel.add(send, BorderLayout.EAST);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBorder(
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        );

        bottom.add(inputPanel, BorderLayout.CENTER);
        bottom.add(clear, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        loadAnswers();

        // Welcome messages
        chat.append("Puchnewala: Hey! Welcome to Puchnewala App.\n");
        chat.append("Puchnewala: I am your personal study assistant.\n");
        chat.append("Puchnewala: Ask me about Java, exams, internships or anything related to studies.\n");
        chat.append("Puchnewala: First, tell me your name!\n\n");

        // Button actions
        send.addActionListener(e -> reply());

        message.addActionListener(e -> reply());

        clear.addActionListener(e -> {
            chat.setText("");
            chat.append("Puchnewala: Fresh start! What do you want to ask?\n\n");
        });

        setVisible(true);
    }

    // Knowledge base of the chatbot
    void loadAnswers() {

        answers.put("hello",
            "Hey! How is your day going?");

        answers.put("name",
            "I am Puchnewala, your personal study assistant!");

        answers.put("java",
            "Java is a popular object-oriented programming language. "
            + "You can use it to develop desktop, web and mobile applications.");

        answers.put("oop",
            "OOP has four main pillars: Encapsulation, Inheritance, "
            + "Polymorphism and Abstraction.");

        answers.put("exam",
            "Don't panic! Focus on important topics, prepare short notes "
            + "and practice previous year questions.");

        answers.put("internship",
            "Build small projects, improve your coding skills "
            + "and keep your resume updated.");

        answers.put("project",
            "A good project solves a real problem. Start with basic features "
            + "and improve it step by step.");

        answers.put("study",
            "Try studying for 25 minutes and take a 5-minute break. "
            + "Make a realistic timetable and stay consistent.");

        answers.put("stress",
            "Take a deep breath! You don't have to complete everything "
            + "at once. Start with one small task.");

        answers.put("motivation",
            "Don't compare your journey with others. "
            + "Your small improvements will create big results.");

        answers.put("thanks",
            "You're welcome! Happy to help you.");

        answers.put("bye",
            "Goodbye! Keep learning and keep growing.");

        answers.put("help",
            "I can help you with Java, OOP, exams, projects, "
            + "internships, study tips and motivation.");
    }

    // NLP text preprocessing
    String cleanText(String text) {

        return text.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    // Generate chatbot response
    String findAnswer(String input) {

        String text = cleanText(input);

        if (text.isEmpty()) {
            return "Please enter a message!";
        }

        // Greeting
        if (text.matches(".*\\b(hello|hi|hey|hii)\\b.*")) {
            return answers.get("hello");
        }

        // Name recognition
        if (text.contains("your name") || text.equals("name")) {
            return answers.get("name");
        }

        if (text.startsWith("my name is")) {

            String name = input.substring(
                input.toLowerCase().indexOf("my name is")
                + "my name is".length()
            ).trim();

            if (!name.isEmpty()) {
                return "Nice to meet you, " + name
                    + "! Let's learn something new today.";
            }
        }

        // Java questions
        if (text.contains("java") || text.contains("programming")) {
            return answers.get("java");
        }

        // OOP questions
        if (text.contains("oop") || text.contains("inheritance")
                || text.contains("polymorphism")
                || text.contains("encapsulation")
                || text.contains("abstraction")) {
            return answers.get("oop");
        }

        // Exam preparation
        if (text.contains("exam") || text.contains("paper")
                || text.contains("preparation")) {
            return answers.get("exam");
        }

        // Internship guidance
        if (text.contains("internship") || text.contains("career")
                || text.contains("job")) {
            return answers.get("internship");
        }

        // Projects
        if (text.contains("project")) {
            return answers.get("project");
        }

        // Study tips
        if (text.contains("study") || text.contains("timetable")
                || text.contains("learning")) {
            return answers.get("study");
        }

        // Emotional support
        if (text.contains("stress") || text.contains("tired")
                || text.contains("sad") || text.contains("upset")) {
            return answers.get("stress");
        }

        // Motivation
        if (text.contains("motivate") || text.contains("motivation")) {
            return answers.get("motivation");
        }

        // Thank you
        if (text.contains("thank")) {
            return answers.get("thanks");
        }

        // Goodbye
        if (text.contains("bye") || text.contains("goodbye")) {
            return answers.get("bye");
        }

        // Help
        if (text.contains("help") || text.contains("what can you do")) {
            return answers.get("help");
        }

        // Default response
        return "I haven't learned about this topic yet! "
             + "Try asking me about Java, exams, projects or internships.";
    }

    // Send and display messages
    void reply() {

        String userText = message.getText().trim();

        if (userText.isEmpty()) {
            return;
        }

        chat.append("You: " + userText + "\n");

        String response = findAnswer(userText);

        chat.append("Puchnewala: " + response + "\n\n");

        message.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new PuchnewalaApp();
        });
    }
}

