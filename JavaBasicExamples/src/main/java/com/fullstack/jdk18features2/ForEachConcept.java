package com.fullstack.jdk18features2;

import java.util.ArrayList;
import java.util.List;

public class ForEachConcept {

	public static void main(String[] args) {
		
		List<String> branchNameList = new ArrayList<String>();
		
		branchNameList.add("IT");
		branchNameList.add("COMPUTER");
		branchNameList.add("CIVIL");
		branchNameList.add("ELECTRONICS");
		branchNameList.add("IT");
		branchNameList.add("MECHANICAL");
		
	//	System.out.println(branchNameList);
		
	/*
	 * for(String branch : branchNameList) { System.out.println(branch); }
	 * 
	 */
		
	//	branchNameList.forEach(System.out::println);
		
		branchNameList.forEach(branch -> System.out.println(branch));
	}
	
}
