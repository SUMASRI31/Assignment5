package com.codegnan.Assignment5;
import java.util.Scanner;
public class GeometryApp {
	
;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   
		        Scanner scanner = new Scanner(System.in);

		       
		        System.out.print("Enter four side lengths (a b c d): ");
		        int a = scanner.nextInt();
		        int b = scanner.nextInt();
		        int c = scanner.nextInt();
		        int d = scanner.nextInt();

		       
		        if (a == b && b == c && c == d) {
		            System.out.println("Square");
		        } else if (a == c && b == d) {
		            System.out.println("Rectangle");
		        } else {
		            System.out.println("Other");
		        }

		        scanner.close();
	}
}
		    
		


	


