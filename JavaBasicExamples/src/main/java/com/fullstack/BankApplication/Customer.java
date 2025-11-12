package com.fullstack.BankApplication;

public class Customer {

	private long custAccountNumber;
	
	private String custPassword;

	public long getCustAccountNumber() {
		return custAccountNumber;
	}

	public void setCustAccountNumber(long custAccountNumber) {
		this.custAccountNumber = custAccountNumber;
	}

	public String getCustPassword() {
		return custPassword;
	}

	public void setCustPassword(String custPassword) {
		this.custPassword = custPassword;
	}

	public Customer(long custAccountNumber, String custPassword) {
		super();
		this.custAccountNumber = custAccountNumber;
		this.custPassword = custPassword;
	}
	
	
}
