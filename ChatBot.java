import java.io.*;
import java.util.ArrayList;
import java.util.Random;
 
public class ChatBot {
 
    private ArrayList<FAQEntry> knowledgeBase = new ArrayList<>();
    private static final String FILE_NAME = "faq.txt";
    private static final double MATCH_THRESHOLD = 0.15;
    private Random random = new Random();
 
    private static final String[] GENERIC_REPLIES = {
            "That's interesting, tell me more.",
            "I see. Can you explain a bit more?",
            "Got it. What else would you like to know?",
            "Hmm, I am not fully sure about that, but I am listening.",
            "Okay, go on."
    };
 
    public ChatBot() {
        loadDefaultFAQs();
        loadFAQsFromFile();
    }
 
    private void loadDefaultFAQs() {
        knowledgeBase.add(new FAQEntry("What is your name", "I am a chatbot created to help answer your questions."));
        knowledgeBase.add(new FAQEntry("How are you", "I am doing great, thank you for asking!"));
        knowledgeBase.add(new FAQEntry("What can you do", "I can answer frequently asked questions and chat with you."));
        knowledgeBase.add(new FAQEntry("How do I contact support", "You can contact support by emailing support@example.com."));
        knowledgeBase.add(new FAQEntry("What are your working hours", "We are available from 9 AM to 6 PM, Monday to Saturday."));
        knowledgeBase.add(new FAQEntry("Bye", "Goodbye! Have a great day."));
        knowledgeBase.add(new FAQEntry("Hi", "Hello! How can I help you today?"));
        knowledgeBase.add(new FAQEntry("Hello", "Hi there! What can I do for you?"));
        knowledgeBase.add(new FAQEntry("Thank you", "You're welcome!"));
        knowledgeBase.add(new FAQEntry("Thanks", "No problem, happy to help!"));
        knowledgeBase.add(new FAQEntry("Ok", "Alright, let me know if you need anything else."));
        knowledgeBase.add(new FAQEntry("Who made you", "I was built in Java as a rule based chatbot project."));
        knowledgeBase.add(new FAQEntry("What is your age", "I am ageless, just a program ready to chat."));
        knowledgeBase.add(new FAQEntry("Good morning", "Good morning! Hope you have a great day."));
        knowledgeBase.add(new FAQEntry("Good night", "Good night! Sleep well."));
    }
 
    private void loadFAQsFromFile() {
 
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
 
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
 
            String line;
            while ((line = reader.readLine()) != null) {
 
                String[] parts = line.split("\\|", 2);
                if (parts.length == 2) {
                    knowledgeBase.add(new FAQEntry(parts[0].trim(), parts[1].trim()));
                }
            }
 
        } catch (IOException e) {
            System.out.println("Error loading FAQ file");
        }
    }
 
    public void trainNewFAQ(String question, String answer) {
 
        knowledgeBase.add(new FAQEntry(question, answer));
 
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(question + "|" + answer + "\n");
        } catch (IOException e) {
            System.out.println("Error saving new FAQ");
        }
    }
 
    public String getResponse(String userMessage) {
 
        if (userMessage == null || userMessage.trim().isEmpty()) {
            return "Please type something so I can help you.";
        }
 
        var userKeywords = NLP.extractKeywords(userMessage);
 
        FAQEntry bestMatch = null;
        double bestScore = 0.0;
 
        for (FAQEntry entry : knowledgeBase) {
 
            double score = NLP.similarity(userKeywords, entry.getKeywords());
 
            if (score > bestScore) {
                bestScore = score;
                bestMatch = entry;
            }
        }
 
        if (bestMatch != null && bestScore >= MATCH_THRESHOLD) {
            return bestMatch.getAnswer();
        }
 
        return GENERIC_REPLIES[random.nextInt(GENERIC_REPLIES.length)];
    }
}