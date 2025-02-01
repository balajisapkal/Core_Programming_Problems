package com.bridgelabz.method.secondlevel;

import java.util.Scanner;

public class CheckLeapYear {
    // Method to check given year is leap year or not
    public static boolean LeapYearCheck(int year)
    {
        boolean isLeap = false;
        if(year <= 1582)
        {
            System.out.println("The LeapYear program only works after 1582");
        }
        if(year % 4 == 0 || year % 100 !=0 || year % 400 == 0)
        {
            isLeap = true;
        }else {
            isLeap = false;
        }
        return isLeap;
    }
    public static void main(String[] args) {
        // take input (year) from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a year : ");
        int year = scan.nextInt();
        boolean isLeap = LeapYearCheck(year);
        // print year is leap year or not
        if(isLeap)
        {
            System.out.println(year+" is a Leap year");
        }else {
            System.out.println(year+" is NOT a leap year");
        }
    }
}
