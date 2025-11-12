package com.fullstack.ifelsecontrolstmt;

import java.util.Scanner;

public class IfElseConcept {

	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Please Enter the age : ");
		int age = scanner.nextInt();
		
	/*	if (age >= 18) {
			
			System.out.println("Eligible For Vote");
			
		} else {

			System.out.println("Not Eligible For Vote");
		} */
		
	//	System.out.println(age >= 18 ? "Eligible For Vote" : "Not Eligible For Vote");

	//	System.out.println(isValidForVote(age));
		
		System.out.println(isValidatoForVoteboolean(age));

		scanner.close();
	}
	
	static String isValidForVote(int age) {
		
		return age >= 18 ? "Valid For Vote" : "Not Valid for Vote";
	}
	
	static boolean isValidatoForVoteboolean(int age){
		return age >= 18 ? true : false;
	}
}
