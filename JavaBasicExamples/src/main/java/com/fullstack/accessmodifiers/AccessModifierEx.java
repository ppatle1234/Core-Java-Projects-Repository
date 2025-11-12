package com.fullstack.accessmodifiers;
 
                      // ------ Private Concept ---

class Customer {
	
	private class Product {
		
	}
	
	public Customer() {
		// TODO Auto-generated constructor stub
	}
	
	private int custId = 101;
	
	String custName = "Prashant";
	
	void show() {
		System.out.println(custId);
	}
}

public class AccessModifierEx {

	public static void main(String[] args) {
		
		Customer customer = new Customer();
		customer.show();
		System.out.println(customer.custName);
	}
}
