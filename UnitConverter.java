package org.example;


import java.util.Scanner;

public class UnitConverter {

    // 1. Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // 2. Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // 3. Kilometer to Mile
    public static double kmToMile(double km) {
        return km * 0.621371;
    }

    // 4. Mile to Kilometer
    public static double mileToKm(double mile) {
        return mile * 1.60934;
    }

    // 5. Kilogram to Pound
    public static double kgToPound(double kg) {
        return kg * 2.20462;
    }

    // 6. Meter to Centimeter
    public static double meterToCm(double meter) {
        return meter * 100;
    }

    // 7. Hour to Minute
    public static double hourToMinute(double hour) {
        return hour * 60;
    }

    // 8. Minute to Second
    public static double minuteToSecond(double minute) {
        return minute * 60;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double value;
        double result;

        while (true) {

            System.out.println("===========================");
            System.out.println("       UNIT CONVERTER");
            System.out.println("===========================");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Kilometer to Mile");
            System.out.println("4. Mile to Kilometer");
            System.out.println("5. Kilogram to Pound");
            System.out.println("6. Meter to Centimeter");
            System.out.println("7. Hour to Minute");
            System.out.println("8. Minute to Second");
            System.out.println("0. Exit");
            System.out.println("===========================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Thank you for using Unit Converter!");
                break;
            }

            if (choice < 0 || choice > 8) {
                System.out.println("Invalid choice! Please try again.");
                continue;
            }

            System.out.print("Enter value: ");
            value = sc.nextDouble();

            switch (choice) {

                case 1:
                    result = celsiusToFahrenheit(value);
                    System.out.println("Result: " + result + " Fahrenheit");
                    break;

                case 2:
                    result = fahrenheitToCelsius(value);
                    System.out.println("Result: " + result + " Celsius");
                    break;

                case 3:
                    result = kmToMile(value);
                    System.out.println("Result: " + result + " Miles");
                    break;

                case 4:
                    result = mileToKm(value);
                    System.out.println("Result: " + result + " Kilometers");
                    break;

                case 5:
                    result = kgToPound(value);
                    System.out.println("Result: " + result + " Pounds");
                    break;

                case 6:
                    result = meterToCm(value);
                    System.out.println("Result: " + result + " Centimeters");
                    break;

                case 7:
                    result = hourToMinute(value);
                    System.out.println("Result: " + result + " Minutes");
                    break;

                case 8:
                    result = minuteToSecond(value);
                    System.out.println("Result: " + result + " Seconds");
                    break;
            }

            System.out.println();
        }

        sc.close();
    }
}
