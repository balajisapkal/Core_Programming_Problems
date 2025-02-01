package com.bridgelabz.controlflowstatement.secondlevel;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        // take input (marks of subjects) from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a marks physcis : ");
        int physicsMarks = scan.nextInt();
        System.out.println("Enter a marks of chemistry : ");
        int chemistryMarks = scan.nextInt();
        System.out.println("Enter a marks of maths : ");
        int mathMarks = scan.nextInt();
        // calculate total marks
        int total = physicsMarks+chemistryMarks+mathMarks;
        double percentage = ((double) total/300)*100;
        // print garde base on percentage
        if(percentage >= 80)
        {
            System.out.println("A");
        } else if (percentage >= 70 && percentage <=79) {
            System.out.println("B");
        } else if (percentage >= 60 && percentage <=69) {
            System.out.println("C");
        } else if (percentage >= 50 && percentage <= 59) {
            System.out.println("D");
        } else if (percentage >= 40 && percentage <= 49) {
            System.out.println("E");
        }else{
            System.out.println("R");
        }
    }
}
