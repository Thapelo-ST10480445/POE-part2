/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatappm;

/**
 *
 * @author thape
 */
import java.util.Scanner;

public class ChatAppM {

    private static Scanner scanner = new Scanner(System.in);
    private static final Login login = new Login();
    private static boolean loggedIn = false;

    public static void main(String[] args) {
        // ========== REGISTRATION ==========
        System.out.println("=== QuickChat Registration ===");
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter username (must contain '_' and max 5 chars): ");
        String username = scanner.nextLine();
        System.out.print("Enter password (min 8 chars, uppercase, digit, special): ");
        String password = scanner.nextLine();
        System.out.print("Enter cell phone number (+27XXXXXXXXX): ");
        String cell = scanner.nextLine();

        String regResult = login.registerUser(username, password, cell, firstName, lastName);
        System.out.println(regResult);

        if (!regResult.equals("User successfully registered.")) {
            System.out.println("Registration failed. Exiting.");
            return;
        }

        // ========== LOGIN ==========
        int attempts = 0;
        while (!loggedIn && attempts < 3) {
            System.out.print("\nLogin - Enter username: ");
            String loginUser = scanner.nextLine();
            System.out.print("Enter password: ");
            String loginPass = scanner.nextLine();
            if (login.loginUser(loginUser, loginPass)) {
                loggedIn = true;
                System.out.println(login.returnLoginStatus(true));
            } else {
                attempts++;
                System.out.println(login.returnLoginStatus(false));
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Exiting.");
            return;
        }

        // ========== MESSAGING SYSTEM ==========
        System.out.println("\nWelcome to QuickChat");
        System.out.print("How many messages would you like to send? ");
        int numMessages = Integer.parseInt(scanner.nextLine());

        boolean quit = false;
        while (!quit) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                sendMessages(numMessages);
            } else if (choice == 2) {
                System.out.println("Coming Soon.");
            } else if (choice == 3) {
                quit = true;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void sendMessages(int totalMessages) {
        Message currentMessage = null;
        int messagesCreated = 0;

        while (messagesCreated < totalMessages) {
            System.out.println("\n--- New Message ---");
            System.out.print("Recipient cell number (e.g., +27718693002): ");
            String recipient = scanner.nextLine();
            System.out.print("Message (max 250 characters): ");
            String messageText = scanner.nextLine();

            if (messageText.length() > 250) {
                int excess = messageText.length() - 250;
                System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                continue;
            }

            currentMessage = new Message(recipient, messageText, messagesCreated + 1);

            String cellValidation = currentMessage.checkRecipientCell();
            System.out.println(cellValidation);
            if (cellValidation.contains("incorrectly formatted")) {
                continue;
            }

            System.out.println("Options: 1) Send Message  2) Disregard Message  3) Store Message to send later");
            System.out.print("Your choice: ");
            int action = Integer.parseInt(scanner.nextLine());

            if (action == 1) {
                System.out.println(currentMessage.sentMessage(1));
                System.out.println("\n--- Message Sent ---");
                System.out.println("Message ID: " + currentMessage.getMessageID());
                System.out.println("Message Hash: " + currentMessage.getMessageHash());
                System.out.println("Recipient: " + currentMessage.getRecipient());
                System.out.println("Message: " + currentMessage.getMessageText());
            } else if (action == 2) {
                System.out.println(currentMessage.sentMessage(2));
            } else if (action == 3) {
                System.out.println(currentMessage.sentMessage(3));
            } else {
                System.out.println("Invalid action. Message discarded.");
            }

            messagesCreated++;
        }

        if (currentMessage != null) {
            int totalSent = currentMessage.returnTotalMessages();
            System.out.println("\nTotal number of messages sent this session: " + totalSent);
        } else {
            System.out.println("\nNo messages were created.");
        }
    }
}
  
