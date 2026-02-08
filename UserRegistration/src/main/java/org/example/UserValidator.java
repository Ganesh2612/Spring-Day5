package org.example;

@FunctionalInterface
public interface UserValidator {
    boolean validate(String input) throws InvalidUserDetailsException;

}
