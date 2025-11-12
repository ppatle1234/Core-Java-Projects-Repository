package com.fullstack.filehandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileEx {

	public static void main(String[] args) {
		
		File file = new File("D://J2EE/abc.txt");
		
		try {
			Scanner scanner = new Scanner(file);
			
		     String	fileData = scanner.nextLine();
		     
		     System.out.println(fileData);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
