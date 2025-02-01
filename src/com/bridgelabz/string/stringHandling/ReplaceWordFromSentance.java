package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class ReplaceWordFromSentance {
    // Method for replace the one word with other using replaceAll in-built
    public static String replaceWord(String sentence, String oldWord, String newWord)
    {
        return sentence.replaceAll(oldWord, newWord);
    }
    public static void main(String[] args) {
        // take a two string input from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a sentence : ");
        String sentence = scan.nextLine();
        System.out.println("Enter a word that replace : ");
        String oldWord = scan.next();
        System.out.println("Enter a new word : ");
        String newWord = scan.next();
        String updatedString = replaceWord(sentence, oldWord, newWord);
        // print the result
        System.out.println("After replace the word sentence is : "+updatedString);
    }
}
