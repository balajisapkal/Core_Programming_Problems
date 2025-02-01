package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class CountDownNumber {
    public static void main(String[] args) {
        // take an input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a staring value : ");
        int inputNumber = scan.nextInt();
        // print the count-down till given number
        while(inputNumber>=1)
        {
            System.out.println(inputNumber);
            inputNumber--;
        }
    }
}
