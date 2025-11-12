package com.fullstack.stringconcept;

public class StringConcept {

	public static void main(String[] args) {

		String s1 = "Java";

		String s2 = new String("Java");
		
		
		System.out.println(s1 == s2); // false
		System.out.println(s1.equals(s2));// true
		System.out.println(s1.equalsIgnoreCase(s2));// true

		System.out.println(s1.compareTo(s2));

		System.out.println(s1.charAt(2));

		System.out.println(s1.length());

		s1.concat(s2);// //Immutable

		System.out.println(s1);

		StringBuffer buffer1 = new StringBuffer("Full Stack");
		StringBuffer buffer2 = new StringBuffer("Developer");

		buffer1.append(buffer2);// Mutable

		System.out.println(buffer1);

		StringBuilder builder1 = new StringBuilder("Pune");
		StringBuilder builder2 = new StringBuilder("India");

		builder1.append(builder2);// Mutable

		System.out.println(builder1);

		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());

	}

}
