package com.fullstack.collectionframework2;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapEx {

	public static void main(String[] args) {

		Map<String, String> map = new LinkedHashMap<String, String>();

		map.put("ID : ", "101");
		map.put("Name : ", "Prashant");
		map.put("Address : ", "Pune");
		map.put("Salary : ", "789033");
		map.put("Name : ", "Arnav");

		// map.forEach((k,v) -> System.out.println(k + " " + v));

		for (Map.Entry<String, String> m : map.entrySet()) {
	//		map.put("Gender : ", "Male");                        // because of this code we get concurrentmodificationexception
			System.out.println(m.getKey() + " : " + m.getValue());
		}
	}
}
