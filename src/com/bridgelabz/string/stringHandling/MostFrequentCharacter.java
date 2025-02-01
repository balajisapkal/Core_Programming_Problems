package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class MostFrequentCharacter {
    public static char findMostFrequentChar(String str) {
        int[] freq = new int[256]; // Array to store frequency of each character (ASCII)

        // Count occurrences of each character
        for (char ch : str.toCharArray()) {
            freq[ch]++;
        }

        // Find the character with the highest frequency
        char mostFrequentChar = '\0';
        int maxCount = 0;

        for (char ch : str.toCharArray()) {
            if (freq[ch] > maxCount) {
                maxCount = freq[ch];
                mostFrequentChar = ch;
            }
        }

        return mostFrequentChar;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        // Find and display the most frequent character
        char result = findMostFrequentChar(str);
        System.out.println("Most Frequent Character: '" + result + "'");

        scanner.close();
    }
}

