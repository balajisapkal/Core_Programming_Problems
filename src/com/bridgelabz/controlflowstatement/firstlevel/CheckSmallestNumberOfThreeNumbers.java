package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class CheckSmallestNumberOfThreeNumbers {
    public static void main(String[] args) {
        // take an input numbers from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a three Numbers : ");
        int firstNumber = scan.nextInt();
        int secondNumber = scan.nextInt();
        int thirsNumber = scan.nextInt();
        // calculate smallest Number
        boolean isSmalllest = firstNumber < secondNumber && firstNumber < thirsNumber;
        // print the smallest number
        System.out.println("is the first Number is smallest number : "+isSmalllest);
    }
}
