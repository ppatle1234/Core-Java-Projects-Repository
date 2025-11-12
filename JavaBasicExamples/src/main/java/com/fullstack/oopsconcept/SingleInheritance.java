package com.fullstack.oopsconcept;

class Department {
	
	void showDeptInfo(int deptId, String deptName) {
		System.out.println("\n Dept Id : "+ deptId + "\n Dept Name : "+ deptName);
	}
}

class Employee extends Department {
	
	void showEmpInfo(int empId, String empName, double empSalary) {
		System.out.println("\n Emp Id : " + empId + "\n Emp Name : " + empName + "\n Emp Salary : " + empSalary);
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		
	//	Employee employee = (Employee) new Department();
		
		Employee employee = new Employee();
		employee.showDeptInfo(101, "HR");
		employee.showEmpInfo(1, "Prashant", 95032.99);
	}
}
