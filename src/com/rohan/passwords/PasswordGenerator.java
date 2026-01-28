package com.rohan.passwords;

public class PasswordGenerator {
    String generatePassword(boolean useUppercase, boolean useLowercase, boolean useNumbers, boolean useSpecialChars, int length) {
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()=+[]{}|<>?/~";
        StringBuilder characterPool = new StringBuilder();

        StringBuilder characterOption = new StringBuilder();
        characterOption.append(lower);
        characterOption.append(upper);
        characterOption.append(numbers);
        characterOption.append(specialChars);
        String allChar = characterOption.toString();


        for (int i = 0; i < length; i++) {
            characterPool.append(allChar.charAt((int) (Math.random() * allChar.length())));
        }
        return characterPool.toString();
    }
}
