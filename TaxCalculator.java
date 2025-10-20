package com.codegnan.Assignment5;
import java.util.Scanner;
public class TaxCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		        Scanner scanner = new Scanner(System.in);

		        // Input: Income
		        System.out.print("Enter your income (₹): ");
		        int income = scanner.nextInt();

		        int taxPercentage;

		        // Nested if-else for tax calculation
		        if (income <= 10000) {
		            taxPercentage = 0;
		        } else {
		            if (income <= 50000) {
		                taxPercentage = 10;
		            } else {
		                if (income <= 100000) {
		                    taxPercentage = 20;
		                } else {
		                    taxPercentage = 30;
		                }
		            }
		        }

		        // Output
		        System.out.println("Tax Percentage: " + taxPercentage + "%");
		    }
		


	}


