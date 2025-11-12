package com.statics.core;

class Customer {

	static class Product {       // static class
		// Outer class never static...Inner Class Will be Static
	}
	
}

public class StaticEx {

	static int empcode = 1211;    
	// static variable declare with static keyword in class Level
	
	static {
	    System.out.println("Full Stack Java Development.");	   
	    // static block execute before main Method
	}
	
	static {
		System.out.println("Static Block Execution.");      
		// static block
	}
	
	public static void main(String[] args) {
		System.out.println("Main Method Execution.");
		
		show();
		
		StaticEx stat = new StaticEx();
		stat.display();
	}  
	
	static void show() {
		System.out.println("Show Method");    // static method can call directly in main method.
	}
	
	void display() {
		System.out.println("Display Method");
	}
	
	
}
