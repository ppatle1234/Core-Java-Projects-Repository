package com.fullstack.jdk18features2;

import java.util.Arrays;

public class ParallelSortEx {

	public static void main(String[] args) {
		
		int arr[] = { 5 , 8 , 3, 9, 1, 4, 6, 2 };
		
		System.out.println("\n Before Sort : ");
		
		for(int num : arr) {
			System.out.println(num);
		}
		
		System.out.println("\n After Sort : ");
		
		Arrays.parallelSort(arr);       // instead of sort we use parallelSort
		
		for(int num : arr) {
			System.out.println(num);
		}
	}
}
