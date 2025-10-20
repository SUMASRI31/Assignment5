package com.codegnan.Assignment5;

import java.util.Scanner;

public class OnlineShopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
        System.out.print("Enter total cart amount (₹): ");
        double totalAmount = scanner.nextDouble();

        System.out.print("Is it a festival season? (yes/no): ");
        boolean isFestival = scanner.next().equalsIgnoreCase("yes");

        System.out.print("Do you have a premium membership? (yes/no): ");
        boolean isPremiumMember = scanner.next().equalsIgnoreCase("yes");

        double originalAmount = totalAmount;
        double discount = 0;

        if (totalAmount >= 10000) {
            discount += totalAmount * 0.20;
            System.out.println("Cart Discount (20%): ₹" + (totalAmount * 0.20));
        } else if (totalAmount >= 5000) {
            discount += totalAmount * 0.10;
            System.out.println("Cart Discount (10%): ₹" + (totalAmount * 0.10));
        } else {
            System.out.println("Cart Discount: ₹0.00");
        }

        totalAmount -= discount;

        if (isFestival) {
            double festivalDiscount = totalAmount * 0.05;
            discount += festivalDiscount;
            totalAmount -= festivalDiscount;
            System.out.println("Festival Discount (5%): ₹" + festivalDiscount);
        }

        
        if (isPremiumMember) {
            double premiumDiscount = 200;
            discount += premiumDiscount;
            totalAmount -= premiumDiscount;
            System.out.println("Premium Membership Discount (Flat ₹200): ₹" + premiumDiscount);
        }

       
        totalAmount = Math.max(totalAmount, 0);

        System.out.println("\n--- BILL SUMMARY ---");
        System.out.printf("Original Total: ₹%.2f\n");
        System.out.printf("Total Discounts Applied: ₹%.2f\n", discount);
        System.out.printf("Final Payable Amount: ₹%.2f\n", totalAmount);
    }
}
