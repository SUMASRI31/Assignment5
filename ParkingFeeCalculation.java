package com.codegnan.Assignment5;
import java.util.Scanner;
public class ParkingFeeCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		        System.out.print("Enter the vehicle type (Car, Bike, Truck): ");
		        String vehicleType = scanner.next().toLowerCase();

		        System.out.print("Enter the time of arrival (0 - 23): ");
		        int arrival = scanner.nextInt();

		        System.out.print("Enter the time of departure (0 - 23): ");
		        int departure = scanner.nextInt();

		       
		        int hours;
		        if (departure >= arrival) {
		            hours = departure - arrival;
		        } else {
		            hours = (24 - arrival) + departure;
		        }

		        if (hours == 0) {
		            hours = 1; // Minimum 1 hour charge
		        }

		       
		        int ratePerHour = 0;
		        switch (vehicleType) {
		            case "car":
		                ratePerHour = 50;
		                break;
		            case "bike":
		                ratePerHour = 30;
		                break;
		            case "truck":
		                ratePerHour = 100;
		                break;
		            default:
		                System.out.println("Invalid vehicle type.");
		                return;
		        }

		        double baseFee = hours * ratePerHour;

		       
		        double discount = 0;
		        if (hours > 5) {
		            discount = baseFee * 0.20;
		        }

		       
		        boolean isSurchargeApplicable = false;
		        for (int i = 0; i < hours; i++) {
		            int currentHour = (arrival + i) % 24;
		            if (currentHour >= 18 || currentHour < 8) {
		                isSurchargeApplicable = true;
		                break;
		            }
		        }

		        double surcharge = 0;
		        if (isSurchargeApplicable) {
		            surcharge = baseFee * 0.50;
		        }

		        
		        double totalFee = baseFee - discount + surcharge;

		        System.out.println("\n--- PARKING FEE DETAILS ---");
		        System.out.println("Total hours parked: " + hours);
		        System.out.println("Base fee: ₹" + baseFee);
		        System.out.println("Discount: ₹" + discount);
		        System.out.println("Surcharge: ₹" + surcharge);
		        System.out.println("Total parking fee: ₹" + totalFee);
		    }
		


	}


