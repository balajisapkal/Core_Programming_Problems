package com.bridgelabz.method.firstlevel;

import java.util.Scanner;

public class DivideChcolatesEqually {
    // Method to find divided chocolates and remaining chocolates
    public static int[] divideNoOfChcolates(int chcolates, int students)
    {
        int eachStudentChcolates = chcolates / students;
        int remainingChcolates = chcolates % students;
        return new int[]{eachStudentChcolates, remainingChcolates};
    }

    public static void main(String[] args) {
        // take a input from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a numbers of chcolates : ");
        int numberOfChcolates = scan.nextInt();
        System.out.println("Enter a numbers of students : ");
        int numberOfStudents = scan.nextInt();
        // print result
        int[] dividedChcolates = divideNoOfChcolates(numberOfChcolates, numberOfStudents);
        System.out.println("Divided chcolates with students is :"+dividedChcolates[0]+" and remaining chcolates : "+dividedChcolates[1]);
    }
}
