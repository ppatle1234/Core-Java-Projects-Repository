package com.fullstack.collectionframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;import java.util.jar.Attributes.Name;

public class ArrayListEx {

	public static void main(String[] args) {
		
		List<String> listOfNames = new ArrayList<String>();
		
		listOfNames.add("Prashant");
		listOfNames.add("Sanket");
		listOfNames.add("Umesh");
		listOfNames.add("Prashant");
		
		System.out.println(listOfNames);
		
	/*	Iterator<String> iterator = listOfNames.iterator();
		
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}  
		*/
		
	/*
	 * for (String names : listOfNames) { System.out.println(names); }
	 */
		
	/* listOfNames.forEach(name -> System.out.println(name)); */
		
		listOfNames.forEach(System.out::println);
	}
}
