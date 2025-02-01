package com.bridgelabz.method.firstlevel;

import java.util.Scanner;

public class WindChillTemerture {
    // Method to calculate wind chill temperature
    public static double calculateWindChill(double temperture, double windSpeed)
    {
        double windChill = 35.74 + 0.6215 * temperture + (0.4275*temperture - 35.75)*Math.pow(windSpeed,0.16);
        return  windChill;
    }

    public static void main(String[] args) {
        // take input from a user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a temperture : ");
        int temperture = scan.nextInt();
        System.out.println("Enter a wind speed : ");
        int windSpeed = scan.nextInt();
        // print result
        System.out.println("Wind chill temperture is : "+calculateWindChill(temperture,windSpeed));
    }
}
