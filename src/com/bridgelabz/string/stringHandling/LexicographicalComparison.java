package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class LexicographicalComparison {
    // Method to compare two string and return difference the length
    public static int compareString(String firstString, String secondString)
    {
        int firstStringLength = firstString.length();
        int secondStringLength = secondString.length();
        int minLength = Math.min(firstStringLength, secondStringLength);
        for(int i = 0;i<minLength;i++)
        {
            if(firstString.charAt(i) != secondString.charAt(i))
            {
                return firstString.charAt(i) - secondString.charAt(i);
            }
        }
        return firstStringLength - secondStringLength;
    }

    public static void main(String[] args) {
        // take a string input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first string : ");
        String firstString = scan.next();
        System.out.println("Enter a second string : ");
        String secondString = scan.next();
        int result = compareString(firstString, secondString);
        // print the string is lexicographically order or not
        if(result < 0)
        {
            System.out.println(firstString+" is come before "+secondString);
        } else if (result > 0) {
            System.out.println(firstString+" is come after "+secondString);
        }else{
            System.out.println("Both string are equal");
        }
    }
}
