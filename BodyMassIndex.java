package com.codegnan.Assignment5;


import java.util.Scanner;

public class BodyMassIndex {
	

	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	       
	        System.out.print("Enter weight in kilograms: ");
	        double weight = scanner.nextDouble();

	        System.out.print("Enter height in meters: ");
	        double height = scanner.nextDouble();

	       
	        double bmi = weight / (height * height);

	        System.out.printf("Your BMI is: %.2f%n", bmi);

	       
	        if (bmi < 18.5) {
	            System.out.println("Category: Underweight");
	        } else {
	            if (bmi < 25.0) {
	                System.out.println("Category: Normal");
	            } else {
	                if (bmi < 30.0) {
	                    System.out.println("Category: Overweight");
	                } else {
	                    System.out.println("Category: Obese");
	                }
	            }
	        }

	        scanner.close();
	    }
	}

	
     