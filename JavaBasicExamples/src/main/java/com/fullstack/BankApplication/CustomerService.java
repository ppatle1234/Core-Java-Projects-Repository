package com.fullstack.BankApplication;

import java.util.Scanner;

public class CustomerService {

	double custAccBalance = 15000;

	int amount, otp, generatedOTP;

	Scanner scanner = new Scanner(System.in);

	public void deposit() {

		System.out.println("\n Before Deposit Cust Acc Balance is : " + custAccBalance);
		System.out.println("\n Please Enter amount for deposit : ");

		amount = scanner.nextInt();

		custAccBalance += amount;

		System.out.println("\n After Deposit Cust Account Balance is : " + custAccBalance);
	}

	public void withdraw() {

		System.out.println("\n Before Withdraw Cust Acc Balance is : " + custAccBalance);
		System.out.println("\n Please Enter amount for Withdraw : ");

		amount = scanner.nextInt();

		if(custAccBalance >= amount) {
			custAccBalance -= amount;
			System.out.println("\n After Withdraw Cust Account Balance is : " + custAccBalance);
		} else {
			System.out.println("\n Insufficient Funds");
		}
	}

	public void transfer() {

		System.out.println("\n Before Transfer Cust Acc Balance is : " + custAccBalance);
		System.out.println("\n Please Enter amount for Withdraw : ");

		amount = scanner.nextInt();

		if (custAccBalance >= amount) {

			otp = generateOTP();
			System.out.println("\n Please Enter OTP : " + otp);

			generatedOTP = scanner.nextInt();

			if (otp == generatedOTP) {
				custAccBalance -= amount;
				System.out.println("\n After Transfer Cust Acc Balance is : " + custAccBalance);
			} else {
				System.out.println("Invalid Otp");
			}

		} else {
			System.out.println("Insufficient Funds.");
		}
	}

	public void logOut() {

		System.out.println("Logout Successfully.");
		System.exit(0);
	}

	int generateOTP() {
		return (int) (Math.random() * 9000 + 1000);
	}
}
