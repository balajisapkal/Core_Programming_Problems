package com.bridgelabz.array.firstlevel;

import java.util.Scanner;

public class MultiplicationTableOfGivenNumber {
    public static void main(String[] args) {
        // take an input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number to create an table : ");
        int n = scan.nextInt();
        int[] arr = new int[10];
        // calculate multiplication table
        for(int i=1;i<=arr.length;i++)
        {
            arr[i-1] = n*i;
        }
        // print the multiplication table
        for(int i = 1;i<arr.length;i++)
        {
            System.out.println(n+"*"+i+"="+arr[i-1]);
        }
    }
}
