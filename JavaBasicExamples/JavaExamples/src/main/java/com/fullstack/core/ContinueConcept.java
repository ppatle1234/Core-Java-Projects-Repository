package com.fullstack.core;

import java.util.Iterator;

public class ContinueConcept {

	public static void main(String[] args) {
		
		for(int i=1; i<=10; i++) {
			if(i == 6) {
				continue;
			}
			System.out.println(i);
		}
	}
}
