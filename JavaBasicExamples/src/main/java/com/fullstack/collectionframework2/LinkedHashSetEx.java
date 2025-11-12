package com.fullstack.collectionframework2;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetEx {

	public static void main(String[] args) {
		
		Set<String> set = new LinkedHashSet<String>();
		
		set.add("Java");
		set.add(null);
		set.add("React Js");
		set.add("Python");
		set.add(null);
		set.add("Java");
		
		set.forEach(System.out::println);
	}
}
