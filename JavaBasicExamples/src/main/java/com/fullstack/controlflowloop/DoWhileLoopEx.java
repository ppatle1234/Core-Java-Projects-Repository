package com.fullstack.controlflowloop;

public class DoWhileLoopEx {

	public static void main(String[] args) {
		
		/*
		 * int age = 17;
		 * 
		 * do { System.out.println("Eligible For Vote"); } while (age >= 18);
		 */
		
		/*
		 * int i = 1;
		 * 
		 * do { System.out.println(i); i++; } while (i <= 10);       // Increment
		 */
		
		
		int i = 10;
		
		do {
			System.out.println(i);
			i--;
		} while (i >= 1);
		
	}
}
