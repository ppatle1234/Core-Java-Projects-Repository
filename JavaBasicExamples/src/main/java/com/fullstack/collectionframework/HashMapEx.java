package com.fullstack.collectionframework;

import java.util.HashMap;
import java.util.Map;

public class HashMapEx {

	public static void main(String[] args) {

		Map<String, String> hashMap = new HashMap<String, String>();

		hashMap.put("Id : ","101");
		hashMap.put("Name : ", "Prashant");
		hashMap.put(null, "XYZ");
		hashMap.put("Salary : ", "20974");
		hashMap.put("Role : ", "Java Developer");
		hashMap.put(null, "ABC");
		hashMap.put(null, null);
		
	//	System.out.println(hashMap);
		
	/*
	 * for(Map.Entry<String, String> map : hashMap.entrySet()) {
	 * System.out.println(map.getKey() + ": " + map.getValue()); }
	 */
		
	//	hashMap.forEach((k, v) -> System.out.println(k + " : " + v));
		
	//	hashMap.entrySet().stream().forEach(System.out::println);
		
		hashMap.entrySet().stream().forEach(emp -> System.out.println(emp.getKey() + " : " + emp.getValue()));
	}
}
