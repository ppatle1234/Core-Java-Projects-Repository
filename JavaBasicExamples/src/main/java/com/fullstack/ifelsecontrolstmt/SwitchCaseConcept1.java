package com.fullstack.ifelsecontrolstmt;

import java.util.Scanner;

public class SwitchCaseConcept1 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("\n Please Enter the Type \n 1. NEFT \n 2. IMPS \n 3. RTGS ");
		
		int ch = scanner.nextInt();
		
	/*	switch (key) {
		case value:
			
			break;

		default:
			break;
		}                 */
		
		switch (ch) {
		case 1 :
			System.out.println("NEFT");
			break;
			
		case 2 :
			System.out.println("IMPS");
			break;
			
		case 3 :
			System.out.println("RTGS");
			break;
			
		default: 
			System.out.println("Invalid Choice");
			break;
		}
		
		
	}
}
