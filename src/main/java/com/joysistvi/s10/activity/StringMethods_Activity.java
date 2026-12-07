package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String message = "Exploring the World of Technology";

        System.out.println("Original String: " + message);

        // Checks if the message contains the word World
        boolean hasWorld = message.contains("World");
        System.out.println("contains(): " + hasWorld);

        // Checks if the message ends with Technology
        boolean hasEnding = message.endsWith("Technology");
        System.out.println("endsWith(): " + hasEnding);

        // Checks if the message starts with Exploring
        boolean hasBeginning = message.startsWith("Exploring");
        System.out.println("startsWith(): " + hasBeginning);

        // Finds the position of the word Technology
        int position = message.indexOf("Technology");
        System.out.println("indexOf(): " + position);

        // Removes extra spaces from the beginning and end
        String spacedText = "   Welcome, Everyone!   ";
        String cleanedText = spacedText.trim();
        System.out.println("trim(): " + cleanedText);

        // Replaces the word Technology with Innovation
        String updatedMessage = message.replace("Technology", "Innovation");
        System.out.println("replace(): " + updatedMessage);

        // Converts the word SCHOOL into a character array
        char[] letters = "SCHOOL".toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        // Converts a boolean value into a String
        boolean isStudent = true;
        String convertedValue = String.valueOf(isStudent);
        System.out.println("valueOf(): " + convertedValue);

    }
}
