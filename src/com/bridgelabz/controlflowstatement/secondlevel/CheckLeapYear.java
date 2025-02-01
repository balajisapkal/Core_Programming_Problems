package com.bridgelabz.controlflowstatement.secondlevel;

import java.util.Scanner;

public class CheckLeapYear {
    public static void main(String[] args) {
        // take a input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a year : ");
        int year = scan.nextInt();
        // check given year is leap year or not and print
        if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
        {
            System.out.println("Given year is leap year");
        }else{
            System.out.println("Given year is NOT leap year");
        }
    }
}
