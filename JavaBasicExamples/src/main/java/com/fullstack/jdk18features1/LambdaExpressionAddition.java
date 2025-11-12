package com.fullstack.jdk18features1;

interface Addition {
	
	void add(int n1, int n2);
}

public class LambdaExpressionAddition {

	public static void main(String[] args) {
		
		Addition addition = (n1, n2) -> System.out.println(n1 + n2);
		
		addition.add(5, 10);
	}
}
