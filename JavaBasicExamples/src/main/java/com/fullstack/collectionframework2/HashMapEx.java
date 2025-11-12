package com.fullstack.collectionframework2;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class HashMapEx {

	public static void main(String[] args) {

		Map<Integer, Product> productMap = new HashMap<Integer, Product>();

		List<Product> productList = new LinkedList<Product>();

		productList.add(new Product(101, "Prashant", 3244.20));
		productList.add(new Product(102, "Kapil", 23443.30));
		productList.add(new Product(103, "Yogesh", 45355.40));

		for (Product product : productList)
		{
			productMap.put(product.getProductId(), product);
		}

		/*
		 * for(Map.Entry<Integer, Product> m : productMap.entrySet()) {
		 * System.out.println(m.getKey() + " : " + m.getValue()); }
		 */
		
	//	productMap.forEach((k,v) -> System.out.println(k + " : " + v));
		
		productMap.entrySet().stream().forEach(System.out::println);
	}
}
