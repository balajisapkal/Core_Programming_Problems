package com.bridgelabz.array.firstlevel;

import java.util.Scanner;

public class StoreOddAndEvenNumberInArray {
    public static void main(String[] args) {
        // take input from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        int[] even = new int[inputNumber/2+1];
        int[] odd = new int[inputNumber/2+1];
        int evenIndex = 0;
        int oddIndex = 0;
        // store even and odd number
        for(int i=0;i<=inputNumber;i++)
        {
           if(i % 2 == 0)
           {
               even[evenIndex++] = i;
           }else {
               odd[oddIndex++] = i;
           }
        }
        System.out.println("EVEN : ");
        for (int j : even) {
            System.out.print(j + ",");
        }
        System.out.println();
        System.out.println("ODD :");
        for (int j : odd) {
            System.out.print(j + ",");
        }

    }
}
