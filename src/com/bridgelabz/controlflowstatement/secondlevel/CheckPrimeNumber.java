package com.bridgelabz.controlflowstatement.secondlevel;

import java.util.Scanner;

public class CheckPrimeNumber {
    public static void main(String[] args) {
        // take an input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int inputNumber = scan.nextInt();
        boolean isPrime = true;
        // check given number is prime or not
        if(inputNumber <= 1)
        {
            isPrime = false;
        }
        for(int i=2;i<inputNumber;i++)
        {
            if(inputNumber % i == 0)
            {
                isPrime = false;
                break;
            }
        }
        // print the prime number or not
        if(isPrime)
        {
            System.out.println("Given Number is Prime Number ");
        }else{
            System.out.println("Given Number is NOT Prime Number");
        }
    }

}
