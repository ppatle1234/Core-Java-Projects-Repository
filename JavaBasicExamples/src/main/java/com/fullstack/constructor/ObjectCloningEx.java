package com.fullstack.constructor;

class Product implements Cloneable {
	
	private int productId;
	
	private String productName;
	
	private double productPrice;
	
	public Product(int productId, String productName, double productPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
				+ "]";
	}
	
}

public class ObjectCloningEx {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Product product = new Product(101, "HP Laptop", 23000.298);
		
		Product product2 = (Product) product.clone();
		
		System.out.println(product2);
	}
}
