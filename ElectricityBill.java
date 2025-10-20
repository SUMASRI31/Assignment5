package com.codegnan.Assignment5;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		        System.out.print("Enter the number of units consumed: ");
		        int units = scanner.nextInt();

		        System.out.print("Are you a senior citizen? (yes/no): ");
		        boolean isSenior = scanner.next().equalsIgnoreCase("yes");

		        double billAmount = calculateBill(units);

		       
		        if (billAmount > 1000) {
		            double surcharge = 0.10 * billAmount;
		            billAmount += surcharge;
		            System.out.printf("Surcharge applied (10%%): ₹%.2f\n", surcharge);
		        }

		       
		        if (isSenior) {
		            double discount = 0.05 * billAmount;
		            billAmount -= discount;
		            System.out.printf("Senior citizen discount (5%%): ₹%.2f\n", discount);
		        }

		       
		        System.out.printf("Total bill to be paid: ₹%.2f\n", billAmount);
		    }
		    public static double calculateBill(int units) {
		        double bill = 0;

		        if (units <= 100) {
		            bill = units * 1.50;
		        } else if (units <= 200) {
		            bill = (100 * 1.50) + ((units - 100) * 2.00);
		        } else if (units <= 300) {
		            bill = (100 * 1.50) + (100 * 2.00) + ((units - 200) * 3.00);
		        } else {
		            bill = (100 * 1.50) + (100 * 2.00) + (100 * 3.00) + ((units - 300) * 5.00);
		        }

		        return bill;
		    }
		

		
		

	}


