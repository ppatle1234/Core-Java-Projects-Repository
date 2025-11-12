package com.enums.hrm.model;

import com.enums.hrm.constant.EmployeeStatus;

public class Employee {

	private int empId;
	
	private String empName;
	
	private double empSalary;
	
	private EmployeeStatus employeeStatus;

	public Employee(int empId, String empName, double empSalary, EmployeeStatus employeeStatus) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSalary = empSalary;
		this.employeeStatus = employeeStatus;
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

	public EmployeeStatus getEmployeeStatus() {
		return employeeStatus;
	}

	public void setEmployeeStatus(EmployeeStatus employeeStatus) {
		this.employeeStatus = employeeStatus;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empSalary=" + empSalary + ", employeeStatus="
				+ employeeStatus + "]";
	}
	
	
}
