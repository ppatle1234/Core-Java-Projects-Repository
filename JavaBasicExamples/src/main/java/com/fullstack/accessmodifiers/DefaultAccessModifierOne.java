package com.fullstack.accessmodifiers;

class Company {
	
	int companyId = 101;
	
	String companyName = "Accenture";
	
	void show() {
		System.out.println("Full Stack Java Developer.");
	}
}

public class DefaultAccessModifierOne {

	public static void main(String[] args) {
		
		Company company = new Company();
		
		System.out.println(company.companyId + " \t "  + company.companyName);
	}
}
