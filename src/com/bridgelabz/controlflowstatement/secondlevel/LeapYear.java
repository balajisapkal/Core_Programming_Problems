package com.bridgelabz.controlflowstatement.secondlevel;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        // take user input
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a year : ");
        int year = scan.nextInt();
        boolean isLeap = false;
        //because leap year concept start from an 1582
        if(year < 1582)
        {
            System.out.println("Invalid year");
        }
        // check year is leap year or not
        if(year % 4 == 0)
        {
            isLeap = true;
            if(year % 100 == 0)
            {
                isLeap = false;
                if(year % 400 == 0)
                {
                    isLeap = true;
                }else {
                    isLeap = false;
                }
            }else {
                isLeap = true;
            }
        }else{
            isLeap = false;
        }
        // print the leap year or not
        if(isLeap)
        {
            System.out.println("Given year is Leap year");
        }else{
            System.out.println("given year is NOT Leap year");
        }
    }
}
