package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class CountDownUsingForLoop {
    public static void main(String[] args) {
        // take an input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a start number : ");
        int inputNumber = scan.nextInt();
        // print the count-down till given number
        for(int i = inputNumber;i>=1;i--)
        {
            System.out.println(i);
        }
    }
}
