package com.bridgelabz.controlflowstatement.firstlevel;

public class CheckNumberDivisbleByFive {
    public static void main(String[] args) {
        // take a variable to store number
        int inputNumber = 20;
        //check given number is divisble by five or not
        if(inputNumber % 5 == 0)
        {
            System.out.println(inputNumber+" is divisble by 5");
        }else{
            System.out.println("NOT divisble by 5");
        }
    }
}
