package com.rohan.passwords;
import java.util.Scanner;

public class TextBaseInterface implements UserInterface {
    private Scanner scanner;
    public TextBaseInterface() {
        this.scanner = new Scanner(System.in);
    }
    @Override
    public int getPasswordLength() {
        System.out.println("Enter desired password length:");
        return scanner.nextInt();
    }

    @Override
    public boolean useUppercase() {
        System.out.println("Include uppercase letters? (y/n):");    
        return scanner.next().equalsIgnoreCase("y");
    }

    @Override
    public boolean useLowercase() {
        System.out.println("Include lowercase letters? (y/n):");
        return scanner.next().equalsIgnoreCase("y");
    }

    @Override
    public boolean useNumbers() {
        System.out.println("Include numbers? (y/n):");
        return scanner.next().equalsIgnoreCase("y");
    }

    @Override
    public boolean useSpecialChars() {
        System.out.println("Include special characters? (y/n):");
        return scanner.next().equalsIgnoreCase("y");
    }

    @Override
    public void displayPassword(String password) {
        System.out.println("Generated Password: " + password);
    }

}
