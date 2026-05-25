import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    private Message message1;
    private Message message2;

    @BeforeEach
    public void setUp() {
        message1 = new Message("+27785357788", "Hi Ricky, can you join us for dinner tonight?", 0);
        message2 = new Message("0785357788",   "Hi Tasneen, did you receive the payment?", 1);
    }

    // ── Message length success ────────────────────────────────────────────────
    @Test
    public void testMessageLengthSuccess() {
        String result = Message.checkMessageLength("Hi Ricky, can you join us for dinner tonight?");
        assertEquals("Message ready to send.", result);
    }

    // ── Message length failure ────────────────────────────────────────────────
    @Test
    public void testMessageLengthFailure() {
        String longMsg = "A".repeat(260);
        int excess = 260 - 250;
        String expected = "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        assertEquals(expected, Message.checkMessageLength(longMsg));
    }

    // ── Recipient cell success — +27785357788 has + so it passes ─────────────
    @Test
    public void testCheckRecipientCellSuccess() {
        assertEquals("Cell phone number successfully captured.", message1.checkRecipientCell());
    }

    // ── Recipient cell failure — use a clearly bad number ────────────────────
    @Test
    public void testCheckRecipientCellFailure() {
        Message badMessage = new Message("12345", "Test message", 0);
        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                badMessage.checkRecipientCell()
        );
    }

    // ── Hash message 1: "Hi Ricky...tonight?" → HIRICKY + TONIGHT ────────────
    @Test
    public void testCreateMessageHashMessage1() {
        String hash = message1.getMessageHash();
        assertEquals(hash.toUpperCase(), hash);
        String[] parts = hash.split(":");
        assertEquals(3, parts.length);
        assertEquals(2, parts[0].length());
        assertEquals("0", parts[1]);
        assertTrue(parts[2].endsWith("HITONIGHT"), "Hash should end with HITONIGHT but was: " + hash);
    }

    // ── Hash message 2: "Hi Tasneen...payment?" → HI + PAYMENT ──────────────
    @Test
    public void testCreateMessageHashMessage2() {
        String hash = message2.getMessageHash();
        String[] parts = hash.split(":");
        assertEquals(3, parts.length);
        assertTrue(parts[2].endsWith("HIPAYMENT"), "Hash should end with HIPAYMENT but was: " + hash);
    }

    // ── Message ID generated ──────────────────────────────────────────────────
    @Test
    public void testMessageIDGenerated() {
        String id = message1.getMessageID();
        System.out.println("Message ID generated: " + id);
        assertNotNull(id);
        assertFalse(id.isEmpty());
    }

    // ── Message ID is 10 characters or less ──────────────────────────────────
    @Test
    public void testCheckMessageID() {
        assertTrue(message1.checkMessageID(), "Message ID should be 10 characters or less");
    }

    // ── SentMessage send ──────────────────────────────────────────────────────
    @Test
    public void testSentMessageSend() {
        assertEquals("Message successfully sent", message1.SentMessage("1"));
    }

    // ── SentMessage disregard ─────────────────────────────────────────────────
    @Test
    public void testSentMessageDisregard() {
        assertEquals("Press 0 to delete the message", message2.SentMessage("2"));
    }

    // ── SentMessage store ─────────────────────────────────────────────────────
    @Test
    public void testSentMessageStore() {
        assertEquals("Message successfully stored", message1.SentMessage("3"));
    }

    // ── printMessages correct order ───────────────────────────────────────────
    @Test
    public void testPrintMessagesOrder() {
        String details = message1.printMessages();
        int idPos        = details.indexOf("Message ID:");
        int hashPos      = details.indexOf("Message Hash:");
        int recipientPos = details.indexOf("Recipient:");
        int messagePos   = details.indexOf("Message:");
        assertTrue(idPos < hashPos);
        assertTrue(hashPos < recipientPos);
        assertTrue(recipientPos < messagePos);
    }

    // ── returnTotalMessages increments ────────────────────────────────────────
    @Test
    public void testReturnTotalMessages() {
        int before = Message.returnTotalMessages();
        message1.SentMessage("1");
        assertEquals(before + 1, Message.returnTotalMessages());
    }
}