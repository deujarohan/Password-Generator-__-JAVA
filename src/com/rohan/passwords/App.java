package com.rohan.passwords;

public class App {
    public static void main(String[] args) {
        UserInterface ui = new TextBaseInterface();
        int length = ui.getPasswordLength();
        boolean useUppercase = ui.useUppercase();
        boolean useLowercase = ui.useLowercase();
        boolean useNumbers = ui.useNumbers();
        boolean useSpecialChars = ui.useSpecialChars();

        PasswordGenerator generator = new PasswordGenerator();
        String password = generator.generatePassword(useUppercase, useLowercase, useNumbers, useSpecialChars, length);
        ui.displayPassword(password);
    }
}
