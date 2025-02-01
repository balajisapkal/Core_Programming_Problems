package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class CheckNumberIsPositiveOrNegative {
    public static void main(String[] args) {
        // take an input number from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        // check number is positive or negative
        if(inputNumber > 0)
        {
            System.out.println("POSITIVE");
        } else if (inputNumber < 0) {
            System.out.println("NEGATIVE");
        }else {
            System.out.println("ZERO");
        }
    }

}
