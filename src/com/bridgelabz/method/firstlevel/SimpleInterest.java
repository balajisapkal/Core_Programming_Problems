package com.bridgelabz.method.firstlevel;

import java.util.Scanner;

public class SimpleInterest {
    // Method to calculate simple interest
    public double Interest(int principal, double rate, int time)
    {
        double simpleInterest = (principal*rate*time) / 100;
        return  simpleInterest;
    }

    public static void main(String[] args) {
        // take an input(principal, rate and time) from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Principle : ");
        int principal = scan.nextInt();
        System.out.println("Enter a Rate : ");
        double rate = scan.nextDouble();
        System.out.println("Enter a Time : ");
        int time = scan.nextInt();
        SimpleInterest si = new SimpleInterest();
        // print simple interest
        System.out.println("Simple Interest of the amount is :"+si.Interest(principal,rate,time));
    }
}
