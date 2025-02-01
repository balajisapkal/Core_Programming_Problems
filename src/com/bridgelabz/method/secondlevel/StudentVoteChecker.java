package com.bridgelabz.method.secondlevel;

import java.util.Scanner;

public class StudentVoteChecker {
    // Method to check student is applicable for vote or not
    public static boolean checkStudentVote(int ageOfStudent)
    {
        boolean isValid = true;
        if(ageOfStudent >= 18)
        {
            isValid = true;
        }else {
            isValid = false;
        }
        return isValid;
    }
    public static void main(String[] args) {
        // take an input (student age) from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a how many student : ");
        int noOfStudent = scan.nextInt();
        System.out.println("Enter a age of each student : ");
        int[] arr = new int[noOfStudent];
        for(int i=0;i<arr.length;i++)
        {
            arr[i] = scan.nextInt();
        }
        // print result
        for(int i = 0;i < arr.length;i++)
        {
          if(checkStudentVote(arr[i]))
          {
              System.out.println(arr[i]+" is student is applicable for voting");
          }else{
              System.out.println(arr[i]+" is student is NOT applicable for voting7");
          }
        }
    }
}
