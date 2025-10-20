package com.codegnan.Assignment5;
import java.util.Scanner;
public class EmployeeSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner scanner = new Scanner(System.in);

		        // Input: years of experience
		        System.out.print("Enter years of experience: ");
		        double experience = scanner.nextDouble();

		        // Input: performance score
		        System.out.print("Enter performance score (0 - 10): ");
		        double performanceScore = scanner.nextDouble();

		        double baseSalary;

		        // Determine base salary
		        if (experience < 2) {
		            baseSalary = 30000;
		        } else if (experience <= 5) {
		            baseSalary = 50000;
		        } else {
		            baseSalary = 70000;
		        }

		        // Calculate bonus if performance score >= 8
		        double bonus = 0;
		        if (performanceScore >= 8) {
		            bonus = baseSalary * 0.10;
		        }

		        double totalSalary = baseSalary + bonus;

		        // Output salary details
		        System.out.println("\n--- SALARY DETAILS ---");
		        System.out.printf("Base Salary: ₹%.2f\n", baseSalary);
		        System.out.printf("Bonus: ₹%.2f\n", bonus);
		        System.out.printf("Total Salary: ₹%.2f\n", totalSalary);
		    }
		


	}


