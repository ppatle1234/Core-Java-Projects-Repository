package com.fullstack.filehandling;

import java.io.File;

public class DeleteFileEx {

	public static void main(String[] args) {
		
		File file = new File("D://J2EE/abc.pdf");
		
		file.delete();
		
		System.out.println("File Deleted Succesfully.");
	}
}
