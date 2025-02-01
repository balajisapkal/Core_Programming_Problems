package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class FindFictorialOfNumber {
    public static void main(String[] args) {
        // take an input number from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        int fact = 1;
        // calculate the factorial of given number
        for(int i =1;i<=inputNumber;i++)
        {
            fact = fact * i;
        }
        // print factorial number
        System.out.println("factorial of number : "+fact);
    }
}
