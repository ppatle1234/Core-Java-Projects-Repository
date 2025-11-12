package com.fullstack.jdk18features1;

@FunctionalInterface
interface Company {
	
	void show();
}

@FunctionalInterface
interface Employee {

	void show();
	
	static void get() {
		System.out.println("I am from Static.");
	}
	
	default void foo() {
		System.out.println("I am from default.");
	}
	
	boolean equals(Object obj);
}

public class FunctionalInterfaceEx {

	public static void main(String[] args) {
		
		Employee employee = () -> System.out.println("Hey");
		
		employee.show();
		Employee.get();
		employee.foo();
	}
}
