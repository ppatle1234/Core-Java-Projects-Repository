package com.fullstack.collectionframework;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapEx {

	public static void main(String[] args) {
	
		Map<String, String> treeMap = new TreeMap<String, String>();
		
		treeMap.put("ID ", "121");
		treeMap.put("Name ", "SWARA");
		treeMap.put("BG ", "O+ve");
		treeMap.put("SALARY", "77455.89");
		treeMap.put("121", "XYS");
		treeMap.put("Gender", null);
		treeMap.put("KS", null);
		treeMap.put("1099", null);
		
	//	System.out.println(treeMap);
		
	/*
	 * for(Map.Entry<String, String> map : treeMap.entrySet()) {
	 * System.out.println(map.getKey() + " : " + map.getValue()); }
	 */
		
	//	treeMap.forEach((k,v) -> System.out.println(k + " : " + v));
		
	//	treeMap.entrySet().stream().forEach(System.out::println);
		
		treeMap.entrySet().stream().forEach(emp -> System.out.println(emp.getKey() + " : " + emp.getValue()));
		
	}
	
}
