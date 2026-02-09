import java.util.Scanner;

public class ChatBot {

    public static String getResponse(String input) {
        input = input.toLowerCase();

        if (input.contains("hello"))
            return "Hello! How can I help you?";
        else if (input.contains("name"))
            return "I am a Java AI Chatbot.";
        else if (input.contains("bye"))
            return "Goodbye!";
        else
            return "Sorry, I don't understand.";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine();

            String response = getResponse(input);
            System.out.println("Bot: " + response);

            if (input.equalsIgnoreCase("bye"))
                break;
        }
        sc.close();
    }
}
