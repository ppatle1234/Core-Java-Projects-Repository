package com.fullstack.oopsconcept2;

import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

class Bank {


	SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
	
	// UPI Payment
	void paymentProcess(int upiId, double amount) {
		System.out.println("\n UPI Id : " + upiId + "\n Amount : " + amount );
	}

	// Internet Banking Payment
	void paymentProcess(long bankAccNo, String bankName, String ifscCode, double amount) {
		System.out.println("\n Bank Acc No : "+ bankAccNo +"\n Bank Name : "+ bankName +
				"\n IFSC Code : "+ ifscCode +"\n amount : "+ amount);
	}

	// Credit Card Payment
	void paymentProcess(int cardNumber, int cvv, Date cardExpiryDate, double amount)  {
         System.out.println("\n Card Number : "+ cardNumber +"\n CVV : "+ cvv +
        		 "\n cardExpirydate : "+ simpleDateFormat.format(cardExpiryDate) + "\n amount : "+ amount);
	}

	// Cash Deposit
	void paymentProcess(long accNo, double amount) {
         System.out.println("\n Acc No : "+ accNo +"\n Amount : "+ amount);
	}
}

public class MethodOverload {

	public static void main(String[] args) throws ParseException {
		
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
		
		Bank bank = new Bank();
		bank.paymentProcess(101, 8903.90);
		bank.paymentProcess(4737445, "Canara Bank", "CDEW21SW", 78483.90);
		bank.paymentProcess(4323223, 943, simpleDateFormat.parse("11-09-2000"), 3244.20);
		bank.paymentProcess(758439983, 95945.30);
		
	}
}
