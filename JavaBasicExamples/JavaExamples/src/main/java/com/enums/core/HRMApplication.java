package com.enums.core;

import java.util.Scanner;
import java.util.stream.Stream;

import com.enums.hrm.constant.EmployeeStatus;
import com.enums.hrm.model.Employee;

public class HRMApplication {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("\n Please Enter Employee Status : ");

		String employeeStatus = scanner.next();

		Stream.of(new Employee(121, "Prashant", 97600.90, EmployeeStatus.ACTIVE),
				new Employee(122, "Utkarsh", 96700.90, EmployeeStatus.ON_HOLD),
				new Employee(123, "Monika", 23600.90, EmployeeStatus.RESIGNED),
				new Employee(124, "Chetan", 17600.90, EmployeeStatus.ACTIVE),
				new Employee(125, "Kunal", 54600.90, EmployeeStatus.TERMINATED))
		.filter(emp -> emp.getEmployeeStatus().toString().equals(employeeStatus)).forEach(System.out::println);
	}
}
