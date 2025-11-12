package com.wrapper.core;

public class AutoboxingEx {

	public static void main(String[] args) {
		
		int empId = 121;
		
		Integer employeeId = empId;  // Autoboxing - convert primitive datatype into wrapper class
		
		System.out.println("\n EmployeeId :-> " + employeeId);
	}
}
