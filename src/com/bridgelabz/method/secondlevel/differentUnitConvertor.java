package com.bridgelabz.method.secondlevel;

public class differentUnitConvertor {
    // Method to convert yards to feet
    public static double convertYardsToFeet(double yard)
    {
        double yards2feet = 3;
        return yard * yards2feet;
    }
    // Method to convert feet to yard
    public static  double convertFeetToYard(double feet)
    {
        double feet2yard = 0.333333;
        return  feet * feet2yard;
    }
    // Method to convert meter to inches
    public static double convertMeterToInches(double meter)
    {
        double meter2inches = 39.3701;
        return meter * meter2inches;
    }
    // Method to convert inches to centimeter
    public static double convertInchesToCentieter(double inches)
    {
        double inches2cm = 2.54;
        return inches * inches2cm;
    }
    public static void main(String[] args) {
        // take a variable to store distance in different unit
          double yard = 2;
          double feet = 6;
          double meter = 100;
          double inches = 24;
          // print the distance
        System.out.println("convert yard to feet : "+convertYardsToFeet(yard));
        System.out.println("convert meter to inches : "+convertMeterToInches(meter));
        System.out.println("convert feet to yard : "+convertFeetToYard(feet));
        System.out.println("convert inches to centimeter : "+convertInchesToCentieter(inches));
    }
}
