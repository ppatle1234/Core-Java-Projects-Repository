package com.fullstack.accessmodifier4;

import com.fullstack.accessmodifier3.PublicHRMConstant;

public class PublicHRMApplication {

	public static void main(String[] args) {
		
		PublicHRMConstant publicHRMConstant = new PublicHRMConstant();
		
		System.out.println(publicHRMConstant.COMPANY_NAME + "\t  " + publicHRMConstant.COMPANY_ADDRESS);
	}
}
