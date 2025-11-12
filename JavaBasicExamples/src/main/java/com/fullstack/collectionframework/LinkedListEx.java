package com.fullstack.collectionframework;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.jar.Attributes.Name;

public class LinkedListEx {
	
	public static void main(String[] args) {
		
		List<Integer> iteratorList = new LinkedList<Integer>();
		
		iteratorList.add(201);
		iteratorList.add(219);
		iteratorList.add(308);
		iteratorList.add(169);
		iteratorList.add(219);
		
		System.out.println(iteratorList);
		

		/*
		 * Iterator<Integer> iterator = iteratorList.iterator();
		 * 
		 * while (iterator.hasNext()) { System.out.println(iterator.next()); }
		 */
		
		/*
		 * for (Integer intg : iteratorList) { System.out.println(intg); }
		 */
		
		iteratorList.forEach(num -> System.out.println(num));
		
	//	iteratorList.forEach(System.out::println);
		
	}

}
