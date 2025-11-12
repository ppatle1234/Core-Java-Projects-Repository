package com.fullstack.oopsconcept3;

interface Department {

	void showDeptInfo(int deptId, String deptName);

	static void set() {
		System.out.println("I am from Static.");
	}

	default void get() {
		System.out.println("I am from default.");
	}
}

interface Employee {

	void showEmployeeInfo(int empId, String empName, double empSalary);
}

abstract class ProductInfo {

	public ProductInfo() {
		// TODO Auto-generated constructor stub
	}
	
	abstract void showProductInfo(int productId, String productName, double productPrice);

	void displayProductInfo(String productDescription, String productCode) {
		System.out.println("\n Product Description : "+ productDescription +"\n Product Code : "+ productCode);
	}
}

class Company extends ProductInfo implements Department, Employee {

	@Override
	public void showEmployeeInfo(int empId, String empName, double empSalary) {
		// TODO Auto-generated method stub
		
		System.out.println("\n Employee Id : "+ empId +"\n Employee Name : "+ empName +
				"\n Employee Salary : "+ empSalary);
	}

	@Override
	void showProductInfo(int productId, String productName, double productPrice) {
		// TODO Auto-generated method stub
		
		System.out.println("\n Product Id : "+ productId +"\n Product Name : "+ productName
				 +"\n Product Price : "+ productPrice);		
	}

	@Override
	public void showDeptInfo(int deptId, String deptName) {
		// TODO Auto-generated method stub
		System.out.println("\n Dept Id : "+ deptId +"\n Dept Name : "+ deptName);
	}
	
	void showCompanyInfo(int cID, String cName) {
		System.out.println("\n Company Id : "+ cID +"\n Company Name : "+ cName);
	}
}

public class AbstractClass {

	public static void main(String[] args) {

		Company company = new Company();
		company.showDeptInfo(101, "IT");
		company.showEmployeeInfo(201, "Prashant", 5434.30);
		company.showProductInfo(301, "Software Mobile App", 46364.20);
		company.displayProductInfo("Software Application Open Source", "SA9021");
		Department.set();
		company.get();
		company.showCompanyInfo(1221, "Tech Mahindra Ltd");
	}
}
