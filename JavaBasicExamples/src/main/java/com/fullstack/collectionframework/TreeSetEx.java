package com.fullstack.collectionframework;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetEx {

	public static void main(String[] args) {
		
		Set<String> treeSet = new TreeSet<String>();
		
		treeSet.add("Kamal");
		treeSet.add("Jatin");
		treeSet.add("Abhinav");		
		treeSet.add("234");
		treeSet.add("Kunal");
		treeSet.add("Saurabh");
		treeSet.add("Kunal");
		treeSet.add("asw");
		treeSet.add("1010");
		treeSet.add("10");
		treeSet.add("Asit");
		
	//	System.out.println(treeSet);
		
	/*
	 * Iterator<String> iterator = treeSet.iterator();
	 * 
	 * while (iterator.hasNext()) { String string = (String) iterator.next();
	 * System.out.println(string); }
	 */
		
		for (String string : treeSet) {
			System.out.println(string);
		}
		
	//	treeSet.forEach(name -> System.out.println(name));
		
	  //	treeSet.forEach(System.out::println);
	}
}
