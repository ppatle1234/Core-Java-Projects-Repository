package com.fullstack.ifelsecontrolstmt;

import java.util.Scanner;

public class NestedIfElseConcept {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Please Enter 3 numbers : ");
		
		int n1 = scanner.nextInt(), n2 = scanner.nextInt(), n3 = scanner.nextInt();
		
		if(n1 >= n2 && n1 >= n3)
		{
			System.out.println("Greate Number n1 : " + n1);
		} 
		else if (n2 >= n1 && n2 >= n3) 
		{
			System.out.println("Greater Number n2 : " + n2);
		} 
		else if (n3 >= n1 && n3 >= n1) 
		{
			System.out.println("Greater Number n3 : " + n3);
		}
		
	}
}
