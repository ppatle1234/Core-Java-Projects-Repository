package com.fullstack.core;

import java.util.Scanner;

public class SwitchCaseExample {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("\n Please enter your choice \n 1. Add \n 2. Sub \n 3. Mul "
				+ "\n 4. Div");
		
		int ch = scanner.nextInt();
		int n1 = 20, n2 = 10;
		
		switch (ch) {
		case 1: // Add
			   System.out.println("\n Add Result : " + (n1 + n2));
			break;
			
			
		case 2: // Sub
			   System.out.println("\n Sub Result : " + (n1 - n2));
			break;
			
		case 3: // Mul
			   System.out.println("\n Mul Result : " + (n1 * n2));
			break;
			
		case 4: // Div
			   System.out.println("\n Div Result : " + (n1 / n2));
			break;

		default:
			System.out.println("Invalid Choice");
			break;
		}
	}
}
