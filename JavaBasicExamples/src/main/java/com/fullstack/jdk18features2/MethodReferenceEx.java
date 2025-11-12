package com.fullstack.jdk18features2;

interface Cust {

	void set();
}

public class MethodReferenceEx {

	static void show() {
		System.out.println("Hello World Java Program");
	}

	public static void main(String[] args) {

		Cust cust = MethodReferenceEx::show;

		cust.set();
	}
}
