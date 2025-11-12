package com.fullstack.collectionframework2;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapEx {

	public static void main(String[] args) {
		
		Map<String, String> map = new ConcurrentHashMap<String, String>();
		
		map.put("ID : ", "101");
		map.put("Address : ", "Pune");
		map.put("Salary : ", "789033");
		map.put("Name : ", "Arnav");
		map.put("Name : ", "Prashant");
		
		for (Map.Entry<String, String> m : map.entrySet()) {
			
			map.put("GENDER", "MALE");
			System.out.println(m.getKey() + " : " + m.getValue());
		}
	
	}
}
