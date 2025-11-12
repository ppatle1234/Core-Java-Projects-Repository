package com.fullstack.jdk18features2;

import java.util.Optional;

public class OptionalClassEx {

	public static void main(String[] args) {
		
		String name = "Javac";
		
		Optional<String> companyName = Optional.ofNullable(name);
		
		System.out.println(companyName);
		
		if (companyName.isPresent()) {
			System.out.println(name.length());
		} else {
			System.out.println("NULL");
		}
	}
}
