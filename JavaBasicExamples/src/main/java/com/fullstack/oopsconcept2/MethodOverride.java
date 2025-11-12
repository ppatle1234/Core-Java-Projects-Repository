package com.fullstack.oopsconcept2;

class Customer {
	
	void show(int custId, String custName, String custAddress) {
		System.out.println("\n Cust Id : "+ custId +"\n Cust Name : "+ custName + 
				"\n Cust Address : "+ custAddress);
	}
	
	/*
	 * Customer displayData(int id, String name) { // Co-variant return type return
	 * new Customer(); }
	 */
}

class Product extends Customer{
	
	
	void show(int productId, String productName, String productDescription) {
		
		 super.show(101, "Rahul", "Nashik");  
		 
	     System.out.println("\n Product Id : "+ productId +"\n Product Name : "+ productName +
	    		 "\n Product Description : "+ productDescription);	     
	}
	
	/*
	 * Product displayData(int id, String name) { // Co-variant return type return
	 * new Product(); }
	 */
}

public class MethodOverride {

	public static void main(String[] args) {
	
		Product product = new Product();
		
		product.show(111, "SONY TV", "Android TV");
	}
}
