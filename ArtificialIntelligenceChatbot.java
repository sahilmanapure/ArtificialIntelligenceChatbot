import java.util.*;

public class ArtificialIntelligenceChatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ChatbotEngine bot = new ChatbotEngine();

        System.out.println("🤖 AI Chatbot Started (type 'exit' to quit)");

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Bot: Goodbye 👋");
                break;
            }

            String response = bot.getResponse(input);
            System.out.println("Bot: " + response);
        }

        sc.close();
    }
}
class ChatbotEngine {
    private IntentRecognizer recognizer;
    private ResponseGenerator generator;

    public ChatbotEngine() {
        recognizer = new IntentRecognizer();
        generator = new ResponseGenerator();
    }

    public String getResponse(String input) {
        String intent = recognizer.detectIntent(input);
        return generator.generate(intent, input);
    }
}
class IntentRecognizer {

    public String detectIntent(String input) {
        input = preprocess(input);

        if (input.contains("hello") || input.contains("hi"))
            return "greeting";

        if (input.contains("price") || input.contains("stock"))
            return "stock_info";

        if (input.contains("buy"))
            return "buy_stock";

        if (input.contains("sell"))
            return "sell_stock";

        if (input.contains("name"))
            return "bot_name";

        return "unknown";
    }

    private String preprocess(String text) {
        return text.toLowerCase().replaceAll("[^a-z ]", "");
    }
}
class ResponseGenerator {

    public String generate(String intent, String input) {

        switch (intent) {
            case "greeting":
                return "Hello! How can I assist you today?";

            case "stock_info":
                return "Stock prices fluctuate based on market demand and supply.";

            case "buy_stock":
                return "To buy stocks, choose a company and quantity.";

            case "sell_stock":
                return "To sell stocks, specify the shares you want to sell.";

            case "bot_name":
                return "I am an advanced AI Chatbot.";

            default:
                return fallbackResponse(input);
        }
    }

    private String fallbackResponse(String input) {
        return "I didn't understand that. Can you rephrase?";
    }
}