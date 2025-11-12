package com.fullstack.jdk18features1;

interface Customer {
	
	void show();
}

public class LambdaExpressionEx {

	public static void main(String[] args) {
		
		Customer customer = () -> System.out.println("Hello World.");
		
		customer.show();
	}
}
