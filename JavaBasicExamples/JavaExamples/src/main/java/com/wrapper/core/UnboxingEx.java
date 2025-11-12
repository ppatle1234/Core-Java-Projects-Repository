package com.wrapper.core;

public class UnboxingEx {

	public static void main(String[] args) {
		
		Double productPrice = 921.09;
		
		double prodPrice = productPrice;   // Unboxing --> Convert WrapperClass into Primitive Type
		
		System.out.println("\n Product Price :-> " + prodPrice);
		
		Integer empCode = 3001;
		int employeeCode = empCode;
		System.out.println("\n Employee Code :-> " + employeeCode);
	}
}
