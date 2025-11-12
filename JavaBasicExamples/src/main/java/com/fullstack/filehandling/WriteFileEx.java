package com.fullstack.filehandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFileEx {

	public static void main(String[] args) {
		
		File file = new File("D://J2EE/abc.txt");
		
		try {
			FileWriter fileWriter = new FileWriter(file);
			
			fileWriter.write("Hello Welcome to FullStack Java Developer.");
			
			fileWriter.close();
			
			System.out.println("File Written Successfully.");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
