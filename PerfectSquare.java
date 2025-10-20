package com.codegnan.Assignment5;

import java.util.Scanner;

public class PerfectSquare {
	
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Input number
	        System.out.print("Enter a number: ");
	        int n = scanner.nextInt();

	        // Check if n is a perfect square using nested if–else
	        if (n >= 0) {
	            int sqrt = (int) Math.sqrt(n);
	            if (sqrt * sqrt == n) {
	                System.out.println("Perfect Square");
	            } else {
	                System.out.println("Not Perfect Square");
	            }
	        } else {
	            System.out.println("Not Perfect Square");
	        }

	        scanner.close();
	    }
	}



	

		
		 

		