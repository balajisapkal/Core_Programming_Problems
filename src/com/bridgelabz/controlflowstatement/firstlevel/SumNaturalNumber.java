package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class SumNaturalNumber {
    public static void main(String[] args) {
        // take input number from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Natural Number : ");
        int inputNumber = scan.nextInt();
        // check is positive and calculate sum of natural number
        if(inputNumber >= 0)
        {
            int sumOfNaturalNumber = inputNumber*(inputNumber+1)/2;
            System.out.println("sum of the Natural Number : "+sumOfNaturalNumber);
        }else{
            System.out.println("Given NUmber is NOT natural number");
        }
    }
}
