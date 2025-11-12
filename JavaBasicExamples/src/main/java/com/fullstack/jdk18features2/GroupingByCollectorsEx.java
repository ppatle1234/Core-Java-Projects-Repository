package com.fullstack.jdk18features2;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Customer {
	
	private int custId;
	
	private String custName;
	
	private String custCity;

	public Customer(int custId, String custName, String custCity) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.custCity = custCity;
	}

	public int getCustId() {
		return custId;
	}

	public void setCustId(int custId) {
		this.custId = custId;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCustCity() {
		return custCity;
	}

	public void setCustCity(String custCity) {
		this.custCity = custCity;
	}

	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", custName=" + custName + ", custCity=" + custCity + "]";
	}
	
	
}

public class GroupingByCollectorsEx {

	public static void main(String[] args) {
		
		List<Customer> customerList = Stream.of(new Customer(101, "Abhinav", "Pune"),
				                                new Customer(102, "Jatin", "Thane"),
				                                new Customer(103, "Kunal", "Mumbai"),
				                                new Customer(104, "Nakul", "Pune"),
				                                new Customer(105, "Hari", "Mumbai")).toList();
		
	     Map<String, Long> counterMap = 	customerList.stream().collect(Collectors.groupingBy(Customer::getCustCity, Collectors.counting()));
	
	//     System.out.println(counterMap);
	     
	     counterMap.forEach((k,v) -> System.out.println(k + " : " + v));
	}
}
