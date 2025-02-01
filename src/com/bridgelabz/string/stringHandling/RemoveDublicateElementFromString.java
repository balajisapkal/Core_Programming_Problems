package com.bridgelabz.string.stringHandling;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDublicateElementFromString {
    // Method for remove all duplicate characters from a given string and return
    //the modified string.
    public static String removeDublicate(String str)
    {
        Set<Character> set = new HashSet<>();
        StringBuilder newStr = new StringBuilder();
        for(char ch : str.toCharArray())
        {
            if(set.add(ch)){
                newStr.append(ch);
            }
        }
       return newStr.toString();
    }
    public static void main(String[] args) {
        // take a string input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        String newStr = removeDublicate(str);
        // print the result
        System.out.println("original String : "+str+" and after the remove duplicate element : "+newStr);
    }
}
