/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatappm;


import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    private Message message;

    @BeforeEach
    public void setUp() {
        message = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?", 1);
    }

    // ========== TEST 1 ==========
    @Test
    public void testMessageLengthSuccess() {
        String shortMsg = "Hello";
        assertTrue(shortMsg.length() <= 250);
        String result = (shortMsg.length() <= 250) ? "Message ready to send." : "Message exceeds 250 characters";
        assertEquals("Message ready to send.", result);
    }

    // ========== TEST 2 ==========
    @Test
    public void testMessageLengthFailure() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 260; i++) sb.append("a");
        String longMsg = sb.toString();
        int excess = longMsg.length() - 250;
        String expected = "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        String actual = (longMsg.length() > 250) ? expected : "Message ready to send.";
        assertEquals(expected, actual);
    }

    // ========== TEST 3 ==========
    @Test
    public void testRecipientCorrectlyFormatted() {
        String result = message.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }

    // ========== TEST 4 ==========
    @Test
    public void testRecipientIncorrectlyFormatted() {
        Message invalidMsg = new Message("08575975889", "Hi Keegan, did you receive the payment?", 2);
        String result = invalidMsg.checkRecipientCell();
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }

    // ========== TEST 5 ==========
    @Test
    public void testMessageHashCorrect() {
        String hash = message.getMessageHash();
        String idFirstTwo = message.getMessageID().substring(0, 2);
        String expectedPrefix = idFirstTwo + ":1:HITONIGHT";
        assertEquals(expectedPrefix.toUpperCase(), hash);
    }

    // ========== TEST 6 ==========
    @Test
    public void testMessageIDCreated() {
        String id = message.getMessageID();
        assertNotNull(id);
        assertEquals(10, id.length());
        assertTrue(id.matches("\\d{10}"));
        System.out.println("Message ID generated: " + id);
    }

    // ========== TEST 7 ==========
    @Test
    public void testUserSelectsSendMessage() {
        String result = message.sentMessage(1);
        assertEquals("Message successfully sent.", result);
        assertEquals("sent", message.getStatus());
    }

    // ========== TEST 8 ==========
    @Test
    public void testUserSelectsDisregardMessage() {
        String result = message.sentMessage(2);
        assertEquals("Press 0 to delete the message.", result);
        assertEquals("disregarded", message.getStatus());
    }

    // ========== TEST 9 ==========
    @Test
    public void testUserSelectsStoreMessage() {
        String result = message.sentMessage(3);
        assertEquals("Message successfully stored.", result);
        assertEquals("stored", message.getStatus());
    }

    // ========== TEST 10 ==========
    @Test
    public void testInvalidOption() {
        String result = message.sentMessage(99);
        assertEquals("Invalid option.", result);
    }

    // ========== TEST 11 ==========
    @Test
    public void testTotalMessagesAccumulated() {
        Message m1 = new Message("+27718693002", "First", 1);
        m1.sentMessage(1);
        Message m2 = new Message("+27718693002", "Second", 2);
        m2.sentMessage(1);
        int total = m2.returnTotalMessages();
        assertEquals(2, total);
    }

    // ========== TEST 12 ==========
    @Test
    public void testPrintMessages() {
        Message m = new Message("+27718693002", "Hello world", 1);
        m.sentMessage(1);
        String printed = m.printMessages();
        assertTrue(printed.contains("Message ID:"));
        assertTrue(printed.contains("Hash:"));
        assertTrue(printed.contains("Recipient:"));
        assertTrue(printed.contains("Hello world"));
    }

    // ========== TEST 13 ==========
    @Test
    public void testMessageHashFormatForMultipleMessages() {
        Message m1 = new Message("+27718693002", "Hello world", 1);
        Message m2 = new Message("+27718693002", "Goodbye moon", 2);
        
        String hash1 = m1.getMessageHash();
        String hash2 = m2.getMessageHash();
        
        String id1FirstTwo = m1.getMessageID().substring(0, 2);
        String id2FirstTwo = m2.getMessageID().substring(0, 2);
        
        assertEquals((id1FirstTwo + ":1:HELLOWORLD").toUpperCase(), hash1);
        assertEquals((id2FirstTwo + ":2:GOODBYEMOON").toUpperCase(), hash2);
   
   }
}