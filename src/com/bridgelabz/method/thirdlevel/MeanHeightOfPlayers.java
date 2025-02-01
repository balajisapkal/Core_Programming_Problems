package com.bridgelabz.method.thirdlevel;

import java.util.Arrays;
import java.util.Scanner;

public class MeanHeightOfPlayers {
    // Method to calculate the sum of an array
    public static int findSum(int[] heightOfStudentArray)
    {
        int sumOfNumber = 0;
        for(int element : heightOfStudentArray)
        {
            sumOfNumber = sumOfNumber + element;
        }
        return sumOfNumber;
    }
    // Method to calculate mean of players height
    public static double findMeanOfPlayers(int[] arr)
    {
        return (double) findSum(arr) / 11;
    }
    // Method to calculate the shortest height from players
    public static int findShortestHeightFromPlayers(int[] arr)
    {
        Arrays.sort(arr);
        return arr[0];
    }
    // Method to calculate the tallest height from players
    public static int findTallestHeightFromPlayers(int[] arr)
    {
        Arrays.sort(arr);
        return arr[arr.length-1];
    }
    public static void main(String[] args) {
        // take an input(height of each players) from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a height of player :");
        int[] heightOfStudentArray = new int[11];
        for(int i =0;i<heightOfStudentArray.length;i++)
        {
            heightOfStudentArray[i] = scan.nextInt();
        }
        for(int i =0;i<heightOfStudentArray.length;i++)
        {
            System.out.println(heightOfStudentArray[i]);
        }
        // print the sum of height of players
        int sum = findSum(heightOfStudentArray);
        System.out.println("Sum of all the height of players : "+sum);
        // print the mean of height of players
        double mean = findMeanOfPlayers(heightOfStudentArray);
        System.out.println("Mean Height of all the players : "+mean);
        // print the shortest height of players
        int sortestHeight = findShortestHeightFromPlayers(heightOfStudentArray);
        System.out.println("Sortest height from all heights from players : "+sortestHeight);
        // print the tallest height of players
        int tallestHeight = findTallestHeightFromPlayers(heightOfStudentArray);
        System.out.println("tallest height from all height from players : "+tallestHeight);
    }
}
