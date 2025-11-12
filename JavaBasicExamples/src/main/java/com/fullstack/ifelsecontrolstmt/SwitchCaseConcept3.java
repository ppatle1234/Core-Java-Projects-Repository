package com.fullstack.ifelsecontrolstmt;

import java.util.Scanner;

public class SwitchCaseConcept3 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter Your Choice : \n 1. Deposit \n 2. Withdraw \n 3. Transfer \n 4. LogOut");

		String ch = scanner.next();
		double custAccountBalance = 10000;

		int amount; 

		switch(ch) {

		case "Deposit":
			System.out.println("\n Before deposit Cust Acc Balance : " + custAccountBalance);
			System.out.println("\n Please Enter amount for deposit : ");

			amount = scanner.nextInt();
			custAccountBalance += amount;

			System.out.println("\n After Deposit Cust Acc Balance : " + custAccountBalance);
			break;

		case "Withdraw":

			System.out.println("\n Before Withdraw Cust Acc Balance : " + custAccountBalance);

			System.out.println("\n Please Enter the Amount for Withdraw : ");

			amount = scanner.nextInt();

			if(custAccountBalance >= amount) {
				custAccountBalance -= amount; 
				System.out.println("\n After Withdraw Cust Acc Balance : " + custAccountBalance);
			} 
			else {
				System.out.println("Insufficient Funds.");
			}

		case "Transfer" :

			System.out.println("\n Before Transfer Cust Acc Balance : "+ custAccountBalance);
			System.out.println("\n Please Enter the Amount for Transfer");

			amount = scanner.nextInt();

			if (custAccountBalance >= amount) {
				custAccountBalance -= amount;
				System.out.println("\n After transfer cust Acc Balance is : " + custAccountBalance);
			} else {
				System.out.println("Insufficinet Funds.");
			}

		case "Logout" :
			System.exit(0);
			break;
		}
	}
}
