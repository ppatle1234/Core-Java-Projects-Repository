package com.fullstack.accessmodifiers;

class Employee {
	
	int empId = 10;
	
	String empName = "Nitin";
	
	void display() {
		System.out.println("Fintech CSI");
	}
}
public class ProtectedAccessModifierOne {

	public static void main(String[] args) {
		
		Employee employee = new Employee();
		
		System.out.println(employee.empId + "\t " + employee.empName);
		employee.display();
	}
	
}
