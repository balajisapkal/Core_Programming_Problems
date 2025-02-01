package com.bridgelabz.array.firstlevel;

import java.util.Scanner;

public class FindMeanHeightOfPlayers {
    public static void main(String[] args) {
        // take an input(how may student playing football and height of each player) from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a how many student playing football : ");
        int n = scan.nextInt();
        System.out.println("Enter a height of each student : ");
        double[] heightOfPlayers = new double[n];
        // take variable to store mean height and sum of all height
        double meanHeight;
        double sumOfHeightOfStudent =0;
        for(int i = 0;i <heightOfPlayers.length;i++)
        {
            heightOfPlayers[i] = scan.nextDouble();
        }
        for(int i=0;i<heightOfPlayers.length;i++)
        {
            sumOfHeightOfStudent = sumOfHeightOfStudent + heightOfPlayers[i];
        }
        // calculate mean height
        meanHeight = sumOfHeightOfStudent / heightOfPlayers.length;
        System.out.println("Mean Height of players : "+meanHeight);
    }
}
