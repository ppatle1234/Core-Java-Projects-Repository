package com.fullstack.jdk18features2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
	
	private int empId;
	
	private String empName;
	
	private double empSalary;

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
	
	
}

public class ForEachEx2 {

	public static void main(String[] args) {
		
		List<Employee> employees = new ArrayList<Employee>();
		
		employees.add(new Employee(101, "Prashant", 57748.20));
		employees.add(new Employee(102, "Shubham", 46363.20));
		employees.add(new Employee(103, "Ganesh", 9234.20));
		employees.add(new Employee(104, "Hitesh", 2139.30));
		
	//	System.out.println(employees);
		
	/*
	 * for(Employee employee : employees) { System.out.println(employee); }
	 */
		
	//	employees.forEach(System.out::println);
		
	//	employees.forEach(e -> System.out.println(e));
	
		System.out.println(employees.stream().sorted(Comparator.comparing(Employee::getEmpSalary)).toList().get(1));
		
	}
}
