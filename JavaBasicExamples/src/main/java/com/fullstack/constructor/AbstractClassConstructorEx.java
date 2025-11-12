package com.fullstack.constructor;

abstract class PaymentProcess {
	
	int custAccNumber;
	
	String bankName;
	
	String ifscCode;

	public PaymentProcess(int custAccNumber, String bankName, String ifscCode) {
		super();
		this.custAccNumber = custAccNumber;
		this.bankName = bankName;
		this.ifscCode = ifscCode;
		
		System.out.println("\n Cust Acc Number : "+ custAccNumber +"\n Bank Name : "+ bankName +
				            "\n ifscCode : "+ ifscCode);
	}

	public int getCustAccNumber() {
		return custAccNumber;
	}

	public void setCustAccNumber(int custAccNumber) {
		this.custAccNumber = custAccNumber;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	@Override
	public String toString() {
		return "PaymentProcess [custAccNumber=" + custAccNumber + ", bankName=" + bankName + ", ifscCode=" + ifscCode
				+ "]";
	}	
	
	
}

class Payment extends PaymentProcess {

	public Payment(int custAccNumber, String bankName, String ifscCode) {
		super(custAccNumber, bankName, ifscCode);
		// TODO Auto-generated constructor stub
	}	
}

public class AbstractClassConstructorEx {

	public static void main(String[] args) {
		
		Payment payment = new Payment(101, "ICICIBank", "I536VS");
		System.out.println(payment);
	}
}
