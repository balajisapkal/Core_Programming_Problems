package com.bridgelabz.string.stringHandling;

import java.util.Arrays;
import java.util.Scanner;

public class CheckStringIsAnagramOrNot {
    // Method for check input string is anagram string or not
    public static boolean StringIsAnagram(String firstString, String secondString)
    {
        firstString = firstString.toLowerCase();
        secondString = secondString.toLowerCase();
        // check the length of both string is same or not
        if(firstString.length() != secondString.length())
        {
            return false;
        }
        // convert string to array
        char[] firstStringArray = firstString.toCharArray();
        char[] secondStringArray = secondString.toCharArray();
        // to sort the array
        Arrays.sort(firstStringArray);
        Arrays.sort(secondStringArray);
        // compare both arrays
        boolean isAnagram = Arrays.equals(firstStringArray, secondStringArray);
        return isAnagram;
    }
    public static void main(String[] args) {
        // take a string input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first string : ");
        String firstString = scan.next();
        System.out.println("Enter a second string : ");
        String secondString = scan.next();
        System.out.println(StringIsAnagram(firstString, secondString));
       // checking for anagram
        if(StringIsAnagram(firstString, secondString))
        {
            System.out.println("Both string are anagram with each other");
        }else {
            System.out.println("Both string are NOT an anagram with each other");
        }
    }
}
