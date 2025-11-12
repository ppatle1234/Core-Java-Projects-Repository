package com.fullstack.core;

import java.util.Scanner;

public class IfElseExample {

	public static void main(String[] args) {
		
	/*	int age = 11;
		if (age >= 18) {
			System.out.println("Eligible for Vote");
		} else {
            System.out.println("Not Eligible For Vote");
		} */
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("\n Please Enter age :");
		int age = scanner.nextInt();
		
    	if(age >= 18) {
			System.out.println("Eligible For Vote");
		} else {
			System.out.println("Not Eligible For Vote");
		}  
		
	//	System.out.println(age >= 18 ? "Eligible For Vote" : "Not Eligible For Vote");
		
		
	} 
}
