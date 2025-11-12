package com.fullstack.collectionframework2;

import java.util.Iterator;
import java.util.Vector;

public class VectorEx {

public static void main(String[] args) {
		
		Vector<String> branchNames = new Vector<String>();
		
		branchNames.add("IT");
		branchNames.add("CIVIL");
		branchNames.add("MECHANICAL");
		branchNames.add("CIVIL");
		branchNames.add("ELCTRONICS");
		
	  // 	System.out.println(branchNames);
		
		Iterator<String> iterator = branchNames.iterator();
		
		while (iterator.hasNext()) {
			String string = (String) iterator.next();
			System.out.println(string);
		}
	}
}
