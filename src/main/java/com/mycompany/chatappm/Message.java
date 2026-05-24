/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatappm;

/**
 *
 * @author thape
 */
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {

    private static int totalMessagesSent = 0;
    private static final List<Message> allMessages = new ArrayList<>();

    private final String messageID;
    private final int numSent;
    private final String recipient;
    private final String messageText;
    private final String messageHash;
    private String status; // "sent", "stored", "disregarded"

    public Message(String recipient, String messageText, int messageNumber) {
        this.recipient = recipient;
        this.messageText = messageText;
        this.numSent = messageNumber;
        this.messageID = generateMessageID();
        this.messageHash = createMessageHash(messageNumber);
        this.status = "pending";
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        Login loginValidator = new Login();
        if (loginValidator.checkCellPhoneNumber(recipient)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    private String createMessageHash(int messageNumber) {
        String firstTwo = messageID.substring(0, 2);
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");
        String hash = firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    public String sentMessage(int choice) {
        switch (choice) {
            case 1 -> {
                status = "sent";
                totalMessagesSent++;
                allMessages.add(this);
                storeMessageInJSON();
                return "Message successfully sent.";
            }
            case 2 -> {
                status = "disregarded";
                return "Press 0 to delete the message.";
            }
            case 3 -> {
                status = "stored";
                allMessages.add(this);
                storeMessageInJSON();
                return "Message successfully stored.";
            }
            default -> {
                return "Invalid option.";
            }
        }
    }

    public String printMessages() {
        if (allMessages.isEmpty()) {
            return "No messages have been sent or stored yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Message m : allMessages) {
            sb.append("Message ID: ").append(m.messageID)
              .append(", Hash: ").append(m.messageHash)
              .append(", Recipient: ").append(m.recipient)
              .append(", Message: ").append(m.messageText)
              .append("\n");
        }
        return sb.toString();
    }

    public int returnTotalMessages() {
        return totalMessagesSent;
    }

    // JSON storage method (inside Message class)
    private void storeMessageInJSON() {
        try (FileWriter fw = new FileWriter("messages.json", true)) {
            String json = String.format(
                "{\"messageID\":\"%s\",\"numSent\":%d,\"recipient\":\"%s\",\"message\":\"%s\",\"hash\":\"%s\",\"status\":\"%s\",\"timestamp\":\"%s\"}\n",
                messageID, numSent, recipient, messageText.replace("\"", "\\\""), messageHash, status,
                LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            );
            fw.write(json);
        } catch (IOException e) {
            System.err.println("Error storing message in JSON: " + e.getMessage());
        }
    }

    private String generateMessageID() {
        Random rand = new Random();
        long id = 1_000_000_000L + (long)(rand.nextDouble() * 9_000_000_000L);
        return String.valueOf(id);
    }

    // Getters
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getStatus() { return status; }
    public int getNumSent() { return numSent; }
}
