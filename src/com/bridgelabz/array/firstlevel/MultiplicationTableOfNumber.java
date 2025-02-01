package com.bridgelabz.array.firstlevel;

import java.util.Scanner;

public class MultiplicationTableOfNumber {
    public static void main(String[] args) {
        // take an input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number from 6 to 9 : ");
        int inputNumber = scan.nextInt();
        int[] numArray = new int[4];
        // calculate and print multiplication table
        for(int i =6;i<=9;i++)
        {
            numArray[i-6] = inputNumber*i;
            System.out.println(inputNumber+"*"+i+"="+numArray[i-6]);
        }
    }
}
