package com.example;

import org.example.UserService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private final UserService service = new UserService();

    @Test
    void testValidEmail() {
        assertTrue(service.isValidEmail("test@example.com"));
    }

    @Test
    void testInvalidEmail() {
        assertFalse(service.isValidEmail("invalid-email"));
    }

    @Test
    void testRegisterUserSuccess() {
        String result = service.registerUser("john", "john@example.com");
        assertEquals("User registered: john", result);
    }

    @Test
    void testRegisterUserInvalidEmailThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.registerUser("john", "invalid");
        });
    }
}
