package com.fullstack.collectionframework2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

class Product implements Comparable<Product> {

	private int productId;

	private String productName;

	private double productPrice;

	public Product(int productId, String productName, double productPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
				+ "]";
	}

	/*
	 * @Override public int compareTo(Product p) { // TODO Auto-generated method
	 * stub if (productId == p.getProductId()) { return 0; } else if(productId >
	 * p.getProductId()) { return 1; } else { return -1; } }
	 */
	
	@Override
	public int compareTo(Product p) {
		// TODO Auto-generated method stub
		if (productPrice == p.getProductPrice())
		{
			return 0;
		}
		else if(productPrice > p.getProductPrice()) {
			return 1;
		}
		else {
			return -1;
		}
	}

}
public class ArrayListEx2 {

	public static void main(String[] args) {

		/*	List<Product> productList = new ArrayList<Product>();

		productList.add(new Product(101, "Prashant", 3244.20));
		productList.add(new Product(102, "Kapil", 23443.30));
        productList.add(new Product(103, "Yogesh", 45355.40));

     //   System.out.println(productList);

        Iterator<Product> iterator = productList.iterator();

        while (iterator.hasNext()) {
        	    productList.add(new Product(104, "Jatin", 42340.32));
        	    productList.add(new Product(105, "Prakash", 456632.30));

        	                                    // Concurrent Modification Exceptions Come called
        	                                    // Fail Fast Iterator
        	                                    ///
			Product product = (Product) iterator.next();
			System.out.println(product);
		}
		 */

		List<Product> productList = new CopyOnWriteArrayList<Product>();

		productList.add(new Product(101, "Prashant", 3244.20));
		productList.add(new Product(102, "Kapil", 23443.30));
		productList.add(new Product(103, "Yogesh", 45355.40));
		productList.add(new Product(104, "Jatin", 42340.32));

		//   System.out.println(productList);

		Iterator<Product> iterator = productList.iterator();

		while (iterator.hasNext()) {

			productList.add(new Product(105, "Prakash", 456632.30));

			// Concurrent Modification Exceptions Not Come called
			// Fail Safe Iterator

			Product product = (Product) iterator.next();
			System.out.println(product);
		}                                                    

		for (Product product : productList) {
			System.out.println(product);
		}                                           

		for (Product product : productList) {
			if (product.getProductPrice() <= 30000.00) {
				System.out.println(product);
			}
		}                                            

		//	productList.forEach(product -> System.out.println(product));

		//	productList.forEach(System.out::println);

		productList.stream().filter(product -> product.getProductPrice() >= 40000.00).forEach(System.out::println); 
	} 

}
