package com.rohan.passwords;

public interface UserInterface {
    public int getPasswordLength();
    public boolean useUppercase();
    public boolean useLowercase();
    public boolean useNumbers();
    public boolean useSpecialChars();
    public void displayPassword(String password);
}
