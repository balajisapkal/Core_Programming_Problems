package com.bridgelabz.controlflowstatement.firstlevel;

import java.util.Scanner;

public class EmployeeBonusCalculator {
    public static void main(String[] args) {
        // take an input from a user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a salary : ");
        double salary = scan.nextDouble();
        System.out.println("Enter a year of service : ");
        int yearOfService = scan.nextInt();
        // check salary of person is increased or not and print
        if(yearOfService >= 5)
        {
            salary =salary * 0.05;
            System.out.println("Salary is incressed");
            System.out.println(" incressed salary is : "+salary);
        }else {
            System.out.println("It not applicable for bonus");
        }

    }

}
