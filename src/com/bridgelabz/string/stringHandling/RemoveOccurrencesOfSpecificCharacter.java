package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class RemoveOccurrencesOfSpecificCharacter {
    // Method for remove the specific character from a string
    public static String removeCharacterFromString(String inputString, char ch)
    {
        return inputString.replace(String.valueOf(ch),"");
    }
    public static void main(String[] args) {
        // take a string input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String inputString = scan.next();
        System.out.println("Enter which character is Remove : ");
        char removedChar = scan.next().charAt(0);
        String result = removeCharacterFromString(inputString, removedChar);
        // print the final string after removed the character
        System.out.println("After the remove the character : "+result);
    }
}
