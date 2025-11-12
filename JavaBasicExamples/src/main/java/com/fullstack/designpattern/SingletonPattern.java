package com.fullstack.designpattern;

class Singleton {
	
	private Singleton() {
		// TODO Auto-generated constructor stub
	}
	
	private static final Singleton singletonInstance = new Singleton();
	
	public static Singleton getSingletoninstance() {
		return singletonInstance;
	}
	
}

public class SingletonPattern {

	public static void main(String[] args) {
		
		Singleton singleton1 = Singleton.getSingletoninstance();
		Singleton singleton2 = Singleton.getSingletoninstance();
		
		System.out.println(singleton1.hashCode());
		System.out.println(singleton2.hashCode());
	}
}
