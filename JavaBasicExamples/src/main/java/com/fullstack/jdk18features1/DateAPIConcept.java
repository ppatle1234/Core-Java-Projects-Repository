package com.fullstack.jdk18features1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class DateAPIConcept {

	public static void main(String[] args) {
		
		/*
		 * System.out.println("\n JDK 7 Date : " + new Date());
		 * 
		 * System.out.println("\n JDK 8 LocalDate : " + LocalDate.now());
		 * 
		 * System.out.println("\n JDK 8 LocalDateTime : " + LocalDateTime.now());
		 * 
		 */
		
	//	System.out.println(LocalDate.now().getYear());
		
	//	System.out.println(LocalDate.now().plusYears(3).isLeapYear());
		
		System.out.println(LocalDate.now().plusWeeks(1).getDayOfMonth());
		
		System.out.println(LocalDate.now().getDayOfMonth());
		
		System.out.println(LocalDate.now().getMonth());
		System.out.println(LocalDate.now().getMonthValue());
		
		System.out.println(LocalDate.now().getDayOfYear());
		
		System.out.println(LocalDate.now().getDayOfWeek());
	}
}
