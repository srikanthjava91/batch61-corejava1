package com.fileio;

import java.io.File;
import java.io.IOException;

////Q) WAP to create a folder in your local system.
public class TestFileDemo2 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !!");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\sri5");
		f.mkdir();

		File f1 = new File(f, "Anand.txt");
		f1.createNewFile();

		System.out.println("main method ended !!");
	}

}
