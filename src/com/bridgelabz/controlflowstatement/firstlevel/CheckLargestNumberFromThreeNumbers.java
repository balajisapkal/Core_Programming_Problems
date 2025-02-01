package com.bridgelabz.controlflowstatement.firstlevel;

public class CheckLargestNumberFromThreeNumbers {
    public static void main(String[] args) {
        // take a variables to store three numbers
        int firstNumber = 10;
        int secondNumber = 20;
        int thirdNumber = 30;
        // calculate largest number
        boolean isFirstLargest = firstNumber > secondNumber && firstNumber > thirdNumber;
        boolean isSecondLargest = secondNumber > firstNumber && secondNumber > thirdNumber;
        boolean isThirdLargest = thirdNumber > firstNumber && thirdNumber > secondNumber;
        // print the largest, second largest and third largest
        System.out.println("is first Number the largest : "+isFirstLargest);
        System.out.println("is second Number the largest : "+isSecondLargest);
        System.out.println("is third Number the largest : "+isThirdLargest);
    }
}
