package com.bridgelabz.method.thirdlevel;

import java.util.Arrays;
import java.util.Scanner;

public class NumberCheckerToPerformNumber {
    // Method to count the digit
    public static int countDigit(int inputNumber)
    {
        int count = 0;
        while (inputNumber != 0)
        {
            inputNumber = inputNumber /10;
            count++;
        }
        return count;
    }
    // Method to store the digit
    public static int[] storeDigits(int inputNumber, int count)
    {
        int[] arr = new int[count];
        for(int i =0;i<arr.length;i++)
        {
            arr[i] = inputNumber % 10;
            inputNumber = inputNumber / 10;
        }
        return arr;
    }
    // Method to reverse the given array
    public static int[] reverseArray(int[] arr)
    {
        int index=0;
        for(int i =arr.length-1;i>=0;i--)
        {
            arr[index] = arr[i];
            index++;
        }
    return arr;
    }
    // Method to check given number is palindrome number or not
    public static boolean checkPalindrome(int inputNumber)
    {
        int temp = inputNumber;
        int r;
        int reverseString=0;
        while(temp > 0)
        {
            r = temp % 10;
            reverseString = (reverseString*10)+r;
            temp = temp / 10;
        }
        return reverseString == inputNumber;
    }
    // Method to check given number is duck number or not
    public static boolean checkDuckNumber(int[] arr)
    {
        boolean isDuck = true;
        for(int i =0;i<arr.length;i++)
        {
            if(arr[i] == 0)
            {
                isDuck = false;
                break;
            }
        }
        return isDuck;
    }
    public static void main(String[] args) {
        // take an input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        // to find count of digits
        int countOfDigit = countDigit(inputNumber);
        System.out.println("Count of digits of an number is "+countOfDigit);
        // to store dits in an array
        int[] digitArray = storeDigits(inputNumber,countOfDigit);
        System.out.println("store digits in array : "+ Arrays.toString(digitArray));
        // reverse to digit array
        System.out.println("Reverse the given array : "+ Arrays.toString(reverseArray(digitArray)));
        // check palindrome or not
       boolean isPalindrome = checkPalindrome(inputNumber);
       if(isPalindrome)
       {
           System.out.println("Given number is palindrome number");
       }else{
           System.out.println("Given number is NOT palindrome number");
       }
       // check the given number is duck number
        boolean isDuck = checkDuckNumber(digitArray);
       if(isDuck)
       {
           System.out.println("Given number is duck number");
       }else{
           System.out.println("Given number is NOT duck number");
       }
    }
}
