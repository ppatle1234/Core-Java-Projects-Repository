package com.fullstack.collectionframework;

import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetEx {

	public static void main(String[] args) {
		
		Set<String> hashSet = new HashSet<String>();
		
		hashSet.add("MI");
		hashSet.add("OPPO");
		hashSet.add(null);
		hashSet.add("VIVO");
		hashSet.add("OPPO");
	    hashSet.add(null);
		
	//	System.out.println(hashSet);
		
	/*
	 * Iterator<String> iterator = hashSet.iterator();
	 * 
	 * while (iterator.hasNext()) { System.out.println(iterator.next()); }
	 */
		
	//	hashSet.forEach(name -> System.out.println(name));
		
		hashSet.forEach(System.out::println);
		
	}
}
