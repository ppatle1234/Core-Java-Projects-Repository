package com.fullstack.collectionframework3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Customer {
	
	private int custId;
	
	private String custName;
	
	private int custAge;

	public Customer(int custId, String custName, int custAge) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.custAge = custAge;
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

	public int getCustAge() {
		return custAge;
	}

	public void setCustAge(int custAge) {
		this.custAge = custAge;
	}

	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", custName=" + custName + ", custAge=" + custAge + "]";
	}
	
}

class NameComparator implements Comparator<Customer> {

	@Override
	public int compare(Customer c1, Customer c2) {
		// TODO Auto-generated method stub		
		return c1.getCustName().compareTo(c2.getCustName());
	}	
}

class AgeComparator implements Comparator<Customer> {

	@Override
	public int compare(Customer c1, Customer c2) {
		// TODO Auto-generated method stub
		if (c1.getCustAge() == c2.getCustAge()) {
			return 0;
		}else if (c1.getCustAge() > c2.getCustAge()) {
			return 1;
		} else {
			return -1;
		}
	}	
}

public class ComparatorEx {

	public static void main(String[] args) {
		
		List<Customer> customers = new ArrayList<Customer>();
		customers.add(new Customer(101, "Jatin", 19));
		customers.add(new Customer(102, "Fahim", 30));
		customers.add(new Customer(103, "Bhushan", 24));
		customers.add(new Customer(104, "Harish", 33));
		
//		customers.remove(0);
		
		System.out.println("------- Name Comparator ----");
		Collections.sort(customers, new NameComparator());
		customers.forEach(System.out::println);
		
		System.out.println("---- Age Comparator -----");
		Collections.sort(customers, new AgeComparator());
		customers.forEach(System.out::println);
	}
}
