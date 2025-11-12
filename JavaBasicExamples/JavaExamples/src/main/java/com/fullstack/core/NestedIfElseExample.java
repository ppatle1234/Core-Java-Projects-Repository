package com.fullstack.core;

import java.util.Scanner;

public class NestedIfElseExample {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("\n Please Enter 3 Numbers : ");
		
		int n1 = scanner.nextInt() , n2 = scanner.nextInt(), n3 = scanner.nextInt();
		
		if(n1 > n2 && n1 > n3) {
			System.out.println("Greater Number : " + n1);
		} else if (n2 > n1 && n2 > n3) {
			System.out.println("Greater Number : " + n2);
		} else {
			System.out.println("Greater Number : " + n3);
		}
		
	}
}
