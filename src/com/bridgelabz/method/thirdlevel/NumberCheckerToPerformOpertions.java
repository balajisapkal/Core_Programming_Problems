package com.bridgelabz.method.thirdlevel;

import java.util.Scanner;

public class NumberCheckerToPerformOpertions {
    public static int[] findFactors(int number) {
        // First loop: Count the number of factors
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        // Create an array to store the factors
        int[] factors = new int[count];

        // Second loop: Find the factors and store them in the array
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }
    // Method to find the greatest factor
    public static int findGreaterFactor(int[] arr)
    {
        int max = arr[0];
        for(int i =0;i< arr.length;i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }
        return max;
    }
    // Method to calculate sum of factor of given number
    public static int findSum(int[] factorArray)
    {
        int sum =0;
        for(int i =0;i<factorArray.length;i++)
        {
            sum = sum + factorArray[i];
        }
        return sum;
    }

    public static void main(String args[])
    {
        // take an input from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
       // factor of given number
        int[] factorArray = findFactors(inputNumber);
        for(int factor : factorArray)
        {
            System.out.println(factor);
        }
        // find the greater factor of number
        System.out.println("Greatest factor from an array is : "+findGreaterFactor(factorArray));
        // find the sum of factors
        System.out.println("sum of factor of given number : "+findSum(factorArray));
        // find the greatest factor
        System.out.println("Greatest factor of given number digit : "+findGreaterFactor(factorArray));
    }
}
