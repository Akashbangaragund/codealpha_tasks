import java.util.Scanner;

public class AIChatbot {

    public static String getResponse(String message) {
        message = message.toLowerCase().trim();

        if (message.contains("hello") ||
            message.contains("hi")) {
            return "Hello! How can I help you?";
        }

        else if (message.contains("your name")) {
            return "I am Java AI Chatbot.";
        }

        else if (message.contains("java")) {
            return "Java is an object-oriented programming language.";
        }

        else if (message.contains("programming")) {
            return "Programming means writing instructions for a computer.";
        }

        else if (message.contains("artificial intelligence") ||
                 message.contains("ai")) {
            return "AI helps computers perform tasks that usually require human intelligence.";
        }

        else if (message.contains("help")) {
            return "You can ask me about Java, programming, or AI.";
        }

        else if (message.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        else {
            return "Sorry, I don't understand. Please ask another question.";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       JAVA AI CHATBOT");
        System.out.println("================================");
        System.out.println("Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");
            String message = input.nextLine();

            if (message.toLowerCase().trim().equals("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            String response = getResponse(message);

            System.out.println("Bot: " + response);
        }

        input.close();
    }
}