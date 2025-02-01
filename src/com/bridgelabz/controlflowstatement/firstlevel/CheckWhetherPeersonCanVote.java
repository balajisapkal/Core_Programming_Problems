package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class CheckWhetherPeersonCanVote {
    public static void main(String[] args) {
        // take input(age) from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a age of the person : ");
        int ageOfPerson = scan.nextInt();
        // check person is applicable for vote or not
        if(ageOfPerson >=18)
        {
            System.out.println("The person can vote");
        }else {
            System.out.println("The person cannot vote");
        }
    }
}
