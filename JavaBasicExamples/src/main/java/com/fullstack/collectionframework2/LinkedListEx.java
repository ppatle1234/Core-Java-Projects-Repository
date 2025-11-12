package com.fullstack.collectionframework2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LinkedListEx {

	public static void main(String[] args) {

		List<Product> productList = new ArrayList<Product>();

		productList.add(new Product(101, "Prashant", 3244.20));
		productList.add(new Product(102, "Kapil", 23443.30));
		productList.add(new Product(103, "Yogesh", 45355.40));
		productList.add(new Product(104, "Jatin", 42340.32));
		
	/*	Iterator<Product> iterator = productList.iterator();
		
		while (iterator.hasNext()) {
			
			Product product = (Product) iterator.next();
			System.out.println(product);
			
		}      */
		
	/*
	 * for (Product product : productList) { System.out.println(product); }
	 */
		
	//	productList.forEach(product -> System.out.println(product));
		
	//	productList.stream().filter(prod -> prod.getProductPrice() >= 40000.90).forEach(System.out::println);
	
		productList.forEach(System.out::println);
	}
}
