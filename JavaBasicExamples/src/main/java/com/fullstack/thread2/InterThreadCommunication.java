
package com.fullstack.thread2;

class Customer {

	int custAccountBalance = 10000;

	synchronized void applyForLoan() {

		System.out.println("Going to Apply for Loan.");

		try {
			System.out.println("Waiting for CIBIL Check.");
			wait();
		} catch (InterruptedException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Eligible For Loan.");
	}

	synchronized void withdraw(int amount) {

		System.out.println("Going to Withdraw Deposit Money : " + amount);

		if (custAccountBalance < amount) {
			System.out.println("Insufficient Fund.");

			System.out.println("Need to wait for Deposit Amount.");

			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		custAccountBalance -= amount;

		System.out.println("Amount withdraw successfully : " + custAccountBalance);
	}

	synchronized void deposit(int amount) {

		System.out.println("Going to Deposit Amount : " + amount);

		custAccountBalance += amount;

		System.out.println("Amount Deposited Successfully...." + custAccountBalance);

		//notify();                // It is use for to call only one wait method at time

		notifyAll();               // It is use for to call one or more wait method.
	}
}

public class InterThreadCommunication {

	public static void main(String[] args) {

		Customer customer = new Customer();

		new Thread() {
			public void run() {
				customer.withdraw(14000);
			};
		}.start();

		new Thread() {
			public void run() {
				customer.deposit(5000);
			};
		}.start();

		new Thread() {
			public void run() {
				customer.applyForLoan();
			};
		}.start();

	}
}
