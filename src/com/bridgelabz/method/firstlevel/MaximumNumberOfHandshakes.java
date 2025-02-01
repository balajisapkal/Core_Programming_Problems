package com.bridgelabz.method.firstlevel;

import java.util.Scanner;

public class MaximumNumberOfHandshakes {
    // Method to calculate maximum number of handshake
    public double Handshakes(int numberOfStudent)
    {
        double maximumNuberHandshakes = (double) (numberOfStudent * (numberOfStudent - 1)) /2;
        return  maximumNuberHandshakes;
    }

    public static void main(String[] args) {
        // take input(number of student) from the user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int numberOfStudent = scan.nextInt();
        MaximumNumberOfHandshakes hs = new MaximumNumberOfHandshakes();
        double handshake = hs.Handshakes(numberOfStudent);
        // print the maximium number of hand shakes
        System.out.println("Hand shakes : "+handshake);
    }
}
