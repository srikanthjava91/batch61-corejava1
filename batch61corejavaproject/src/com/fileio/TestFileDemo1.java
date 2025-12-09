package com.fileio;

import java.io.File;
import java.io.IOException;

//Q) WAP to create a file in your local system.

public class TestFileDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\srikanth1.txt");

		if (!f.exists()) {
			boolean isCreated = f.createNewFile();
			if (isCreated) {
				System.out.println("File has been created successfully !!");
			} else {
				System.out.println("Something Went wrong !!");
			}
		} else {
			System.out.println("The file is already exists with the given name!");
		}

		System.out.println("main method ended !");
	}
}
