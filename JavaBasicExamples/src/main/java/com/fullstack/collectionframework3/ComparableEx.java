package com.fullstack.collectionframework3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {

	private int empId;

	private String empName;

	private int empAge;

	private double empSalary;

	public Employee(int empId, String empName, int empAge, double empSalary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empAge = empAge;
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

	public int getEmpAge() {
		return empAge;
	}

	public void setEmpAge(int empAge) {
		this.empAge = empAge;
	}

	public double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empAge=" + empAge + ", empSalary=" + empSalary
				+ "]";
	}

	@Override
	public int compareTo(Employee e) {
		// TODO Auto-generated method stub
		if (empAge == e.empAge) {
			return 0;
		} else if (empAge < e.empAge) {
			return 1;
		} else {
			return -1;
		}
	}
}

public class ComparableEx {

	public static void main(String[] args) {

		List<Employee> employees = new ArrayList<Employee>();

		employees.add(new Employee(101, "Prashant", 50, 46363.30));
		employees.add(new Employee(102, "Jatin", 24, 90438.30));
		employees.add(new Employee(103, "Kunal", 40, 2341.90));
		employees.add(new Employee(104, "Abhishek", 35, 56780.40));

        Collections.sort(employees);
        
        employees.forEach(System.out::println);
	}
}
