import java.util.ArrayList;
import java.util.Random;

public class Message {

    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String message;
    private String messageHash;

    private static ArrayList<String[]> allSentMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;

    public Message(String recipient, String message, int numSent) {
        this.recipient = recipient;
        this.message = message;
        this.numMessagesSent = numSent;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash();
    }

    private String generateMessageID() {
        Random random = new Random();
        long id = (long)(random.nextDouble() * 9_000_000_000L) + 1_000_000_000L;
        return String.valueOf(id);
    }

    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        if ((recipient.startsWith("+") || recipient.startsWith("0")) && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    public String createMessageHash() {
        String[] words = message.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z0-9]", "");
        String lastWord  = words[words.length - 1].replaceAll("[^a-zA-Z0-9]", "");
        String hash = messageID.substring(0, 2) + ":" + numMessagesSent + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    public String SentMessage(String choice) {
        switch (choice.trim()) {
            case "1":
                totalMessagesSent++;
                allSentMessages.add(new String[]{messageID, messageHash, recipient, message});
                return "Message successfully sent";
            case "2":
                return "Press 0 to delete the message";
            case "3":
                return "Message successfully stored";
            default:
                return "Invalid option selected.";
        }
    }

    public String printMessages() {
        return "Message ID: "   + messageID   + "\n" +
                "Message Hash: " + messageHash + "\n" +
                "Recipient: "    + recipient   + "\n" +
                "Message: "      + message;
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    public static String checkMessageLength(String msg) {
        if (msg.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = msg.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    public void storeMessage() {
        try {
            java.io.FileWriter fw = new java.io.FileWriter("messages.json", true);
            fw.write("{\n");
            fw.write("  \"messageID\": \""   + messageID   + "\",\n");
            fw.write("  \"messageHash\": \"" + messageHash + "\",\n");
            fw.write("  \"recipient\": \""   + recipient   + "\",\n");
            fw.write("  \"message\": \""     + message     + "\"\n");
            fw.write("},\n");
            fw.close();
        } catch (Exception e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }

    public String getMessageID()    { return messageID; }
    public String getRecipient()    { return recipient; }
    public String getMessage()      { return message; }
    public String getMessageHash()  { return messageHash; }
    public int getNumMessagesSent() { return numMessagesSent; }
    public static ArrayList<String[]> getAllSentMessages() { return allSentMessages; }
}
