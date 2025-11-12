package com.fullstack.constructor;

class Company {
	
	private int cId;
	
	private String cName;
	
	public Company(int cId, String cName) {
	
		this.cId = cId;
		this.cName = cName;
		
		// System.out.println("\n Company Id : "+ cId +"\n Company Name : "+ cName);
	}

	public Company() {
		// TODO Auto-generated constructor stub
		
		this(101, "TCS");
	}
		
	void display() {
		System.out.println("\n Company Id : "+ cId +"\n Company Name : "+ cName);
	}
}

public class ConstructorChainingEx {

	public static void main(String[] args) {
	
		Company company = new Company();
		company.display();
	}
}
