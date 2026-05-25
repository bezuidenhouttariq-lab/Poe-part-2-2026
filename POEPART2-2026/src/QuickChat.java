import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Login
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        if (!Login.loginUser(username, password)) {
            System.out.println("Access denied.");
            scanner.close();
            return;
        }

        // Step 2: Welcome message
        System.out.println("\nWelcome to QuickChat.");

        // Step 3: Ask how many messages to send
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("How many messages would you like to send? ");
            try {
                numMessages = Integer.parseInt(scanner.nextLine().trim());
                if (numMessages <= 0) {
                    System.out.println("Please enter a number greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }

        // Step 4: Menu loop
        boolean running = true;
        while (running) {
            System.out.println("\n1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                sendMessages(scanner, numMessages);
            } else if (choice.equals("2")) {
                System.out.println("Coming Soon.");
            } else if (choice.equals("3")) {
                running = false;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }

        // Step 5: Display total messages sent
        System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
        scanner.close();
    }

    private static void sendMessages(Scanner scanner, int numMessages) {
        int sent = 0;

        while (sent < numMessages) {
            System.out.println("\n--- Message " + (sent + 1) + " of " + numMessages + " ---");

            // Get recipient
            System.out.print("Enter recipient cell number: ");
            String recipient = scanner.nextLine().trim();

            // Get and validate message length
            String messageText;
            while (true) {
                System.out.print("Enter message (max 250 characters): ");
                messageText = scanner.nextLine().trim();
                String check = Message.checkMessageLength(messageText);
                System.out.println(check);
                if (check.equals("Message ready to send.")) {
                    break;
                }
            }

            // Create Message object
            Message msg = new Message(recipient, messageText, sent + 1);

            // Check and display message ID
            if (msg.checkMessageID()) {
                System.out.println("Message ID generated: " + msg.getMessageID());
            } else {
                System.out.println("Error: Message ID invalid. Please try again.");
                continue;
            }

            // Validate recipient via Message class
            String cellCheck = msg.checkRecipientCell();
            System.out.println(cellCheck);
            if (cellCheck.contains("incorrectly formatted")) {
                continue;
            }

            // Display hash
            System.out.println("Message Hash: " + msg.getMessageHash());

            // Send / Disregard / Store
            System.out.println("\n1) Send Message");
            System.out.println("2) Disregard Message");
            System.out.println("3) Store Message to send later");
            System.out.print("Choose an option: ");
            String action = scanner.nextLine().trim();

            String result = msg.SentMessage(action);
            System.out.println(result);

            if (action.equals("1")) {
                System.out.println("\n--- Message Details ---");
                System.out.println(msg.printMessages());
                sent++;
            } else if (action.equals("2")) {
                System.out.print("Press 0 to confirm deletion: ");
                if (scanner.nextLine().trim().equals("0")) {
                    System.out.println("Message deleted.");
                }
            } else if (action.equals("3")) {
                msg.storeMessage();
                sent++;
            }
        }

        System.out.println("\nAll " + numMessages + " message(s) processed.");
    }
}
