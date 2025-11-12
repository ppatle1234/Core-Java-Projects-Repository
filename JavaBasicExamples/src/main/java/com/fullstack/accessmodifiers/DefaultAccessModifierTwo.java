package com.fullstack.accessmodifiers;

public class DefaultAccessModifierTwo {

	public static void main(String[] args) {
		
		Company company = new Company();
		System.out.println(company.companyId + "\n" + company.companyName);
		company.show();
	}
}
