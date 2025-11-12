package com.fullstack.oopsconcept;

class Product {

	private int productId;

	private String productName;

	private double productPrice;

	private String productDescription;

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

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
				+ ", productDescription=" + productDescription + "]";
	}

}

public class Encapsulation {

	public static void main(String[] args) {

		Product product = new Product();
		product.setProductId(101);
		product.setProductName("SONY TV");
		product.setProductPrice(32984.90);
		product.setProductDescription("It is Ok");
		
		System.out.println("\n Product Id : "+ product.getProductId() +"\n Product Name : " + 
		      product.getProductName() +"\n Product Price : "+ product.getProductPrice() + 
		      "\n Product Description : " + product.getProductDescription());
	}
}
