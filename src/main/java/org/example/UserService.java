package org.example;

public class UserService {

    public boolean isValidEmail(String email) {
        if (email == null || email == "") {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }

    public String registerUser(String username, String email) {
        if (username == null || username == "") {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email");
        }

        return "User registered: " + username;
    }
}
