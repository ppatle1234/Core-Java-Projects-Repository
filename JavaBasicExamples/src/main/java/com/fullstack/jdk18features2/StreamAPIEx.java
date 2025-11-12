package com.fullstack.jdk18features2;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Product {
	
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
	
	
}

public class StreamAPIEx {

	public static void main(String[] args) {
		
		List<Product> productList = Stream.of(new Product(101,"APPLE PHONE", 98000.30),
				                              new Product(102, "MI PHONE", 23000.30),
				                              new Product(103, "SAMSUNG PHONE", 45320.30),
				                              new Product(104, "OPPO PHONE", 74743.20),
				                              new Product(105, "VIVO PHONE", 15643.20))
				         .collect(Collectors.toList());
		
	//	productList.stream().filter(product -> product.getProductPrice() >= 50000.00).forEach(System.out::println);
	
	//	productList.stream().sorted(Comparator.comparing(Product::getProductPrice).reversed()).forEach(System.out::println);

	//	System.out.println(productList.size());
		
	
	  long count = productList.stream().collect(Collectors.counting());
	  
	  System.out.println(count);
	 
		
		
	}
}
