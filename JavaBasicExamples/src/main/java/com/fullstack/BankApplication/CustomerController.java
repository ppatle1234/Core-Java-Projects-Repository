package com.fullstack.BankApplication;

import java.util.Scanner;

public class CustomerController {

	public static void main(String[] args) {

		CustomerService customerService = new CustomerService();

		Customer customer = new Customer(1234, "FullStack");

		Scanner scanner = new Scanner(System.in);

		boolean flag = false;

		do {

			System.out.println("\n Pls Enter Customer Account Number & Pswd");

			long custAccountNumber = scanner.nextLong();
			String custPassword = scanner.next();

			if (custAccountNumber == customer.getCustAccountNumber() && custPassword.equals(custPassword)) {
				System.out.println("Welcome to Indian Bank.");
				flag = false;
			} else {
				System.out.println("Invalid Credentials... Pls try again.");
				flag = true;
			}

		} while (flag);

		do {

		} while (flag);

		do {
			System.out.println("\n Pls Enter your Choice: \n 1: Deposit \n 2: Withdraw \n 3: Transfer \n 4: Logout");

			int ch = scanner.nextInt();

			switch(ch) {

			case 1: // Deposit

				customerService.deposit();
				break;

			case 2 : // Withdraw

				customerService.withdraw();
				break;

			case 3 : // Transfer

				customerService.transfer();
				break;

			case 4 : // Logout

				customerService.logOut();
				break;

			default :
				System.out.println("Invalid Choice");
				break;
			}	
		}
		while(true);
		
		

	}

}