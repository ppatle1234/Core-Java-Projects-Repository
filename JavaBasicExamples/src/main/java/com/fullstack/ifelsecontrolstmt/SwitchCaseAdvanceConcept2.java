package com.fullstack.ifelsecontrolstmt;

import java.util.Scanner;

public class SwitchCaseAdvanceConcept2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("\n Please Enter Your Choice \n 1.Deposit \n 2.Withdraw \n 3.Transfer");
		String ch = scanner.next();
		
		switch (ch) {
		
		  case "Deposit" :
			 System.out.println("Deposit");
			 break;
			 
		  case "Withdraw" :
			  System.out.println("Withdraw");
			  break;
			  
		  case "Transfer" :
			  System.out.println("Transfer");
			  break;
			  
		  case "Logout" :
			  System.exit(0);
			  break;
		} 
	}
}
