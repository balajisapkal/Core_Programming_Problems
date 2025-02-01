package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class CheckPalindromeString {
    // Method to check string is palindrome or not
    public static boolean checkPalindrome(String str)
    {
        String reverse = "";
        for(int i =0;i<str.length();i++)
        {
            reverse = reverse + str.charAt(i);
        }
        return str.equals(reverse);
    }
    public static void main(String[] args) {
        // take a string input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        boolean isPalindrome = checkPalindrome(str);
        // print the result string is palindrome or not
        if(isPalindrome)
        {
            System.out.println("Given string is palindrome number");
        }else {
            System.out.println("Given string is NOT palindrome number");
        }
    }
}
