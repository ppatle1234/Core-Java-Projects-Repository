package com.fullstack.collectionframework2;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapEx {

	public static void main(String[] args) {
		
		Map<Integer, Product> productMap = new TreeMap<Integer, Product>();
		
		List<Product> productList = new LinkedList<Product>();

		productList.add(new Product(101, "Prashant", 3244.20));
        productList.add(new Product(121, "Anup", 785355.40));
        productList.add(new Product(253, "Sunil", 53423.30));
		productList.add(new Product(102, "Kapil", 23443.30));
        productList.add(new Product(113, "Yogesh", 45355.40));		
        
        for (Product product : productList) {
			productMap.put(product.getProductId(), product);
		}
        
        productMap.forEach((k,v) -> System.out.println(k + " : " + v));
        
        productMap.entrySet().forEach(System.out::println);
		
	}
}
