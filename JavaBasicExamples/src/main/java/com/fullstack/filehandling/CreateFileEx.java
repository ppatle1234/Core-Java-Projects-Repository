package com.fullstack.filehandling;

import java.io.File;
import java.io.IOException;

public class CreateFileEx {

	public static void main(String[] args) {
		
		File file = new File("D://J2EE/abc.pdf");
		
		try {
			if (file.createNewFile()) {
				System.out.println("File Created Successfully. : " + file.getName());
			} else {
                System.out.println("File Already Exist : " + file.getName());
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
