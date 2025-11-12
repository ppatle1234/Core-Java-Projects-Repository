package com.fullstack.accessmodifiers;

public class ProtectedAccessModifierTwo {

	protected String companyName = "TCS";
	
	protected String companyAddress = "Pune";
	
    protected void viewShow() {
		System.out.println("Venture Digital India");
	}
	
	public static void main(String[] args) {
		
		Employee employee = new Employee();
		
		employee.display();
		System.out.println(employee.empId + "\t " + employee.empName);
	}
}
