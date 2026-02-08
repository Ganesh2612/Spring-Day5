package org.example;

import java.util.regex.Pattern;

public class UserRegistrationValidator {

    // Lambda for First Name validation (UC 1)
    public static UserValidator firstNameValidator = (name) -> {
        if (name == null || !Pattern.matches("^[A-Z][a-zA-Z]{2,}$", name)) {
            throw new InvalidUserDetailsException("❌ Invalid First Name: Must start with capital letter and have minimum 3 characters");
        }
        return true;
    };

    // Lambda for Last Name validation (UC 2)
    public static UserValidator lastNameValidator = (name) -> {
        if (name == null || !Pattern.matches("^[A-Z][a-zA-Z]{2,}$", name)) {
            throw new InvalidUserDetailsException("❌ Invalid Last Name: Must start with capital letter and have minimum 3 characters");
        }
        return true;
    };

    // Lambda for Email validation (UC 3)
    public static UserValidator emailValidator = (email) -> {
        String emailPattern = "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$";
        if (email == null || !Pattern.matches(emailPattern, email)) {
            throw new InvalidUserDetailsException("❌ Invalid Email: Format should be abc.xyz@bl.co.in");
        }
        return true;
    };

    // Lambda for Mobile validation (UC 4)
    public static UserValidator mobileValidator = (mobile) -> {
        if (mobile == null || !Pattern.matches("^[0-9]{2}\\s[0-9]{10}$", mobile)) {
            throw new InvalidUserDetailsException("❌ Invalid Mobile: Format should be '91 9919819801' (country code, space, 10 digits)");
        }
        return true;
    };

    // Lambda for Password validation (UC 5-8)
    public static UserValidator passwordValidator = (password) -> {
        // Rule 1: Minimum 8 characters
        if (password == null || password.length() < 8) {
            throw new InvalidUserDetailsException("❌ Invalid Password: Must have minimum 8 characters");
        }

        // Rule 2: At least 1 uppercase
        if (!password.matches(".*[A-Z].*")) {
            throw new InvalidUserDetailsException("❌ Invalid Password: Must have at least 1 uppercase letter");
        }

        // Rule 3: At least 1 numeric digit
        if (!password.matches(".*[0-9].*")) {
            throw new InvalidUserDetailsException("❌ Invalid Password: Must have at least 1 numeric digit");
        }

        // Rule 4: Exactly 1 special character
        long specialCharCount = password.chars()
                .filter(ch -> "!@#$%^&*()_+-=[]{}|;:,.<>?".indexOf(ch) >= 0)
                .count();
        if (specialCharCount != 1) {
            throw new InvalidUserDetailsException("❌ Invalid Password: Must have exactly 1 special character");
        }

        return true;
    };
}
