package com.fullstack.collectionframework4;

import java.util.Objects;

class Employee {

	private int empId;
	
	private String empName;
	
	private double empSalary;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(int empId, String empName, double empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(empId, empName, empSalary);        // Don't Forgot in entire life
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)                                     // Don't Forgot in entire life
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return empId == other.empId && Objects.equals(empName, other.empName)
				&& Double.doubleToLongBits(empSalary) == Double.doubleToLongBits(other.empSalary);
	}
	
	
}

public class EqualsAndHashCodeContracts {
	
	public static void main(String[] args) {
		
		Employee employee = new Employee(101, "PP", 10.10);
		Employee employee2 = new Employee(101, "PP", 10.10);
		
		System.out.println(employee.equals(employee2));
	//	System.out.println(employee2);
		
		System.out.println(employee.hashCode());
		System.out.println(employee2.hashCode());
	}

}
