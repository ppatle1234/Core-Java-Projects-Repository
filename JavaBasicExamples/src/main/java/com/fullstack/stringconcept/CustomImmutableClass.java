package com.fullstack.stringconcept;

import java.util.Date;

final class Employee {

	private final String name;
	private final int id;
	private final Date joiningDate; // mutable type

	public Employee(String name, int id, Date joiningDate) {
		this.name = name;
		this.id = id;
		// create a deep copy of the mutable object
		this.joiningDate = new Date(joiningDate.getTime());
	}

	public String getName() {
		return name;
	}

	public int getId() {
		return id;
	}

	public Date getJoiningDate() {
		// return a copy, not the original object
		return new Date(joiningDate.getTime());
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", joiningDate=" + joiningDate + "]";
	}
}

public class CustomImmutableClass {

	public static void main(String[] args) {
		
		Date date = new Date();
		Employee emp = new Employee("John", 101, date);

		System.out.println("Before: " + emp);

		// Trying to modify original date
		date.setTime(999999999);

		// Trying to modify returned date object
		emp.getJoiningDate().setTime(888888888);

		System.out.println("After:  " + emp);
	}
}
