package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class LongestWordInSentence {
    // Method to find the longest word
    public static String findLongest(String str)
    {
        String[] word = str.split("\\s+");
        String longestWord = "";
        for(String ele : word)
        {
            if(ele.length() >longestWord.length())
            {
                longestWord = ele;
            }
        }
        return longestWord;
    }
    public static void main(String[] args) {
        // take a string input from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.nextLine();
        // called the method
        String longeatWord = findLongest(str);
        System.out.println("Longest word is : "+longeatWord);
    }
}
