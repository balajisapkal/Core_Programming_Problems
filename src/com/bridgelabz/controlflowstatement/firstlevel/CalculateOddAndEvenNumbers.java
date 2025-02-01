package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class CalculateOddAndEvenNumbers {
    public static void main(String[] args) {
        // take input from a user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        System.out.println("Even a numbers : ");
        // print even number
        for(int i =0;i<=inputNumber;i++)
        {
            if(i % 2 == 0) {
                System.out.println(i);
            }
        }
        System.out.println("Odd NUmber :");
        // print odd number
        for(int i =0;i<=inputNumber;i++)
        {
            if(i % 2 != 0)
            {
                System.out.println(i);
            }
        }

    }
}
