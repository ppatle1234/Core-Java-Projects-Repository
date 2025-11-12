package com.fullstack.collectionframework4;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

// Write a Program on HashMap and iterate using forEach  

public class HashMapEx {

	public static void main(String[] args) {

		List<Employee> employeeList = Stream.of(new Employee(101, "Prashant", 3322.10),
				                                new Employee(102, "Arnav", 57374.20),
				                                new Employee(103, "Bhushan", 22542.10)).toList();

		Map<Integer, Employee> employeeMap = new HashMap<Integer, Employee>();

		for (Employee employee : employeeList) {
			employeeMap.put(employee.getEmpId(), employee);
		}

		/*
		 * for(Map.Entry<Integer, Employee> map : employeeMap.entrySet()) {
		 * System.out.println(map.getKey() + " : " + map.getValue()); }
		 */

		/*
		 * for(Map.Entry<Integer, Employee> map : employeeMap.entrySet()) { if
		 * (map.getValue().getEmpSalary() >= 50000.00) { System.out.println(map.getKey()
		 * + " : " + map.getValue()); } }
		 */

		// employeeMap.forEach((k,v) -> System.out.println(k + " : " + v));

		employeeMap.entrySet().stream().filter(m -> m.getValue().getEmpSalary() <= 50000.00)
				.forEach(System.out::println);

	}
}
