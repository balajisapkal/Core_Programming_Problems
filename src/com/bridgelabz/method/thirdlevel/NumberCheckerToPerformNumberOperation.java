package com.bridgelabz.method.thirdlevel;

import java.util.Scanner;

public class NumberCheckerToPerformNumberOperation {
    // Method to count digit of given number
    public static int countDigitOfNumber(int number)
    {
        int countDigit = 0;
        while (number != 0)
        {
            number = number /10;
            countDigit++;
        }
        return countDigit;
    }
    // Method to calculate sum of digits of given number
    public static int finSumDigit(int[] digitArray)
    {
        int sumOfDigit = 0;
        for(int i =0;i<digitArray.length;i++)
        {
            sumOfDigit = sumOfDigit + digitArray[i];
        }
        return sumOfDigit;
    }
    // Method to calculate sum of square of digits of given nujmber
    public static double sumOfSquareOfDigits(int[] arr)
    {
        double sum = 0;
        for(int i =0;i<arr.length;i++)
        {
            double square = Math.pow(arr[i],2);
            sum = sum + square;
        }
        return sum;
    }
    // Method to check given number is harshad number or not
    public static boolean checkHarshadNumber(int[] arr, int number)
    {
        int sum = finSumDigit(arr);
        boolean isHarshadNumber = false;
        for(int i =0;i<arr.length;i++)
        {
            if(number % sum == 0)
            {
                isHarshadNumber = true;
            }
        }
        return isHarshadNumber;
    }
    public static void main(String[] args) {
        // take input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        int count = countDigitOfNumber(inputNumber);
        int[] digitArray = new int[count];
        for(int i = 0;i<digitArray.length;i++)
        {
            digitArray[i] = inputNumber % 10;
            inputNumber = inputNumber / 10;
        }
        // find the count of digits
        System.out.println("count of digits in number :"+countDigitOfNumber(inputNumber));
        // find sum of digits from an array
        System.out.println("sum of the square of digits of number : "+sumOfSquareOfDigits(digitArray));
        // find the harshad number or not
        if(checkHarshadNumber(digitArray,inputNumber))
        {
            System.out.println("Given number is Harshad number");
        }else {
            System.out.println("Given number is NOT an Harshad number");
        }
    }
}
