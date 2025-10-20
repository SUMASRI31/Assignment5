package com.codegnan.Assignment5;
import java.util.Scanner;
public class TrafficLight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner scanner = new Scanner(System.in);

		       
		        System.out.print("Enter the light color (Green, Yellow, Red): ");
		        String lightColor = scanner.nextLine().trim().toLowerCase();

		       
		        System.out.print("Enter the hour (0–23): ");
		        int hour = scanner.nextInt();

		       
		        if (lightColor.equals("green")) {
		            System.out.println("Action: Go");
		        } else if (lightColor.equals("red")) {
		            System.out.println("Action: Stop");
		        } else if (lightColor.equals("yellow")) {
		            if (hour >= 6 && hour < 18) {
		                System.out.println("Action: Slow");
		            } else {
		                System.out.println("Action: Stop");
		            }
		        } else {
		            System.out.println("Invalid light color entered.");
		        }

		        scanner.close();
		    }
		


	}


