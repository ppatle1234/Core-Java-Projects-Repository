package com.fullstack.constructor;

class Employee {
	
	private int empId;

	private String empName;

	private double empSalary;

	private boolean isActive;

	public Employee() {
		// TODO Auto-generated constructor stub

		System.out.println("\n Employee Id : "+ empId + "\n Employee Name : "+ empName +
				"\n Employee Salary : " +  empSalary + "\n Employee Status : "+ isActive);

	}

	public Employee(int empId, String empName, double empSalary, boolean isActive) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
		this.isActive = isActive;
	}

	void show() {
		System.out.println("\n Employee Id : "+ empId +"\n Employee Name : "+ empName +
				 "\n Employee Salary : "+ empSalary +"\n Employee Status : "+ isActive);
	}
	
}

public class ConstructorEx {
	
	public static void main(String[] args) {

		Employee employee = new Employee(101, "Prashant", 5775.30, true);
		employee.show();
	}
}
