package com.bridgelabz.string.stringHandling;

import java.util.Scanner;

public class ToggleCase {
    // Method for Convert uppercase letters to lowercase and vice versa.
    public static String convertInToggleCase(String str)
    {
        StringBuilder newStr = new StringBuilder();
        for(char ch : str.toCharArray())
        {
            if(Character.isLowerCase(ch)){
                newStr = newStr.append(Character.toUpperCase(ch));
            } else if (Character.isUpperCase(ch)) {
                newStr = newStr.append(Character.toLowerCase(ch));
            }else{
                newStr = newStr.append(ch);
            }
        }
        return newStr.toString();
    }
    public static void main(String[] args) {
        // take a string user from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.nextLine();
        String newStr = convertInToggleCase(str);
        // print the toggle case converted string
        System.out.println("Converted String : "+newStr);
    }
}
