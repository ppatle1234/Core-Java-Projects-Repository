package com.fullstack.collectionframework2;

import java.util.HashSet;

                // HashSet allow null element.
                // HashSet does not follows order
public class HashSetEx {

	public static void main(String[] args) {

		HashSet<Product> productSet = new HashSet<Product>();

		productSet.add(new Product(101, "Prashant", 3244.20));
		productSet.add(new Product(102, "Kapil", 23443.30));
		productSet.add(null);
		productSet.add(new Product(103, "Yogesh", 45355.40));
		productSet.add(new Product(104, "Jatin", 42340.32));
		productSet.add(null);

		//	System.out.println(productSet);

		/*	Iterator<Product> iterator = productSet.iterator();

		while (iterator.hasNext()) {
		//	productSet.add(new Product(105, "Aman", 47553.30));
			Product product = (Product) iterator.next();
			System.out.println(product);
		}                                                    */

		/*
		 * for (Product product : productSet) { System.out.println(product); }
		 */

		   productSet.forEach(prod -> System.out.println(prod));

	//	productSet.forEach(System.out::println);

	}
}
