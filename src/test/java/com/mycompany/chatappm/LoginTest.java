/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatappm;



import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private Login login;

    @BeforeEach
    public void setUp() {
        login = new Login();
    }

    // ========== assertEquals TESTS ==========

    @Test
    public void testUsernameCorrectlyFormatted() {
        String result = login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "John", "Doe");
        assertEquals("User successfully registered.", result);
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        String result = login.registerUser("kyle!!!!!!!", "Ch&sec@ke99!", "+27838968976", "John", "Doe");
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", result);
    }

    @Test
    public void testPasswordMeetsComplexity() {
        String result = login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "John", "Doe");
        assertEquals("User successfully registered.", result);
    }

    @Test
    public void testPasswordDoesNotMeetComplexity() {
        String result = login.registerUser("kyl_1", "password", "+27838968976", "John", "Doe");
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", result);
    }

    @Test
    public void testCellPhoneCorrectlyFormatted() {
        String result = login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "John", "Doe");
        assertEquals("User successfully registered.", result);
    }

    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        String result = login.registerUser("kyl_1", "Ch&sec@ke99!", "08966553", "John", "Doe");
        assertEquals("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.", result);
    }

    // ========== assertTrue / assertFalse TESTS ==========

    @Test
    public void testLoginSuccessful() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "John", "Doe");
        boolean result = login.loginUser("kyl_1", "Ch&sec@ke99!");
        assertTrue(result);
    }

    @Test
    public void testLoginFailed() {
        login.registerUser("kyl_1", "Ch&sec@ke99!", "+27838968976", "John", "Doe");
        boolean result = login.loginUser("wrong", "wrong");
        assertFalse(result);
    }

    @Test
    public void testUsernameCorrectlyFormattedBoolean() {
        boolean result = login.checkUserName("kyl_1");
        assertTrue(result);
    }

    @Test
    public void testUsernameIncorrectlyFormattedBoolean() {
        boolean result = login.checkUserName("kyle!!!!!!!");
        assertFalse(result);
    }

    @Test
    public void testPasswordMeetsComplexityBoolean() {
        boolean result = login.checkPasswordComplexity("Ch&sec@ke99!");
        assertTrue(result);
    }

    @Test
    public void testPasswordDoesNotMeetComplexityBoolean() {
        boolean result = login.checkPasswordComplexity("password");
        assertFalse(result);
    }

    @Test
    public void testCellPhoneCorrectlyFormattedBoolean() {
        boolean result = login.checkCellPhoneNumber("+27838968976");
        assertTrue(result);
    }

    @Test
    public void testCellPhoneIncorrectlyFormattedBoolean() {
        boolean result = login.checkCellPhoneNumber("08966553");
        assertFalse(result);
    }
}