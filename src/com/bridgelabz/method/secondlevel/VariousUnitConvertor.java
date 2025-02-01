package com.bridgelabz.method.secondlevel;

public class VariousUnitConvertor {
    // Method to convert km to miles
    public static double convertKmToMiles(double distanceInKm)
    {
        double kmTomiles = 0.621371;
        double distanceKmToMiles = distanceInKm * kmTomiles;
        return distanceKmToMiles;
    }
    // Method to convert miles to km
    public static double convertMilesToKm(double distanceInMiles)
    {
        double milesToKm = 1.60934;
        double distanceMileasToKm = distanceInMiles *milesToKm;
        return distanceMileasToKm;
    }
    // Method to convert meter to feet
    public static double convertMeterToFeet(double distanceInMeter)
    {
        double meterToFeet = 3.28084;
        double distancMeterToFeet = distanceInMeter * meterToFeet;
        return distancMeterToFeet;
    }
    // Method to convert feet to meter
    public static double convertFeetToMeter(double distanceInFeet)
    {
        double feetTometer = 0.3048;
        double distanceFeetToMeter = distanceInFeet * feetTometer;
        return distanceFeetToMeter;
    }
    public static void main(String[] args) {
        // take a variable to store distance in different unit
        double distanceInKm = 0.5;
        double distanceInMiles = 2;
        double distanceInMeter = 6;
        double distanceInFeet = 2;
        double kmToMiles = convertKmToMiles(distanceInKm);
        double milesToKm = convertMilesToKm(distanceInMiles);
        double meterToFeet = convertMeterToFeet(distanceInMeter);
        double feetToMeter = convertFeetToMeter(distanceInFeet);
        // print the converted distance in km
        System.out.println("convert km to miles : "+kmToMiles);
        System.out.println("convert miles to km : "+milesToKm);
        System.out.println("convert meter to feet : "+meterToFeet);
        System.out.println("convert feet to meter : "+feetToMeter);
    }
}
