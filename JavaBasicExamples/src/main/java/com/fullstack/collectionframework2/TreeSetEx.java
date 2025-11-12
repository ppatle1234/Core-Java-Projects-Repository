package com.fullstack.collectionframework2;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

       // Tree Set does not allow null element.
       // Tree Set follows order

public class TreeSetEx {

	public static void main(String[] args) {
		Set<Product> productSet = new TreeSet<Product>();

		productSet.add(new Product(101, "Prashant", 3244.20));
		productSet.add(new Product(102, "Kapil", 23443.30));
		productSet.add(new Product(103, "Yogesh", 45355.40));
		productSet.add(new Product(104, "Jatin", 42340.32));
		
	//	System.out.println(productSet);
		
	/*
	 * Iterator<Product> iterator = productSet.iterator();
	 * 
	 * while (iterator.hasNext()) { Product product = (Product) iterator.next();
	 * System.out.println(product); }
	 */
		
	//	productSet.forEach(pr -> System.out.print(pr));
		
		productSet.forEach(System.out::println);
		
		
	}
}
