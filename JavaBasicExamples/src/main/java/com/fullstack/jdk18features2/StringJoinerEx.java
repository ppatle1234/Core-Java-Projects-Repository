package com.fullstack.jdk18features2;

import java.util.StringJoiner;

public class StringJoinerEx {

	public static void main(String[] args) {
		
		StringJoiner stringJoiner = new StringJoiner(" $ ");
		
		stringJoiner.add("INFOSYS");
		stringJoiner.add("TCS");
		stringJoiner.add("HCL");
		stringJoiner.add("ACCENTURE");
		
		System.out.println(stringJoiner);
	}
}
