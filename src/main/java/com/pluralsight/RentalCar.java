package com.pluralsight;

import java.net.SocketTimeoutException;
import java.util.Scanner;

public class RentalCar {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String pickUpDate;
        int numOfDays;
        String needsTollTag;
        String needsGps;
        String needsRSA;
        int currentAge;

        int underageDriverSurcharge = 30 ;

        System.out.print("What is your date of pick up? MM/DD/YYYY: ");
        pickUpDate = input.nextLine();

        System.out.print("How many days will the car be rented?: ");
        numOfDays = input.nextInt();

        System.out.print("Car toll tags start off at $3.95/day. Do you need one? (Yes/No): ");
        needsTollTag = input.nextLine();

        System.out.print("Car GPS starts off at $2.95/day. Do you need one? (Yes/No): ");
        needsGps = input.nextLine();

        System.out.print("Roadside Assistance starts off at $3.95/day. Do you need it?: ");
        needsRSA = input.nextLine();

        System.out.print("There is a 30% surcharge on the basic car rental for drivers under 25. How old are you?: ");
        currentAge = input.nextInt();

        double baseCost = 29.99 * numOfDays;
        double optionsCost = 0;

        if (needsTollTag.equalsIgnoreCase("yes")){
            optionsCost += 3.95 * numOfDays;
        }
        if (needsGps.equalsIgnoreCase("yes")){
            optionsCost += 2.95 * numOfDays;
        }
        if (needsRSA.equalsIgnoreCase("yes")){
            optionsCost += 3.95 * numOfDays;
        }
        double totalCost = baseCost + optionsCost;

        if (currentAge<25){
            totalCost *= 1.30;
        }
        System.out.println("Rental Summary");
        System.out.println("Pick up date: " + pickUpDate);
        System.out.println("Days rented: " + numOfDays);
        System.out.printf("Base Cost: $%.2f" , baseCost );
        System.out.println("");
        System.out.printf("Options Cost: $%.2f" , optionsCost);
        System.out.println("");
        System.out.printf("Total Cost: $%.2f" , totalCost);
        System.out.println("");

    }

}

