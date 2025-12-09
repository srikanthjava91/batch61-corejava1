package com.fileio;

import java.io.File;
import java.io.IOException;

//WAP to find the count of a files in a give folder and print all the names.
public class TestFileDemo3 {

	public static void main(String[] args) throws IOException {

		File f = new File("C:\\Users\\srknt\\Srikanth Java");
		String[] names = f.list();
		int count = 0;

		for (String name : names) {
			System.out.println(name);
			count++;
		}

		System.out.println("Total Space :" + f.getTotalSpace());
		System.out.println("Free Space :" + f.getFreeSpace());
		System.out.println("path : " + f.getAbsolutePath());
		System.out.println("path1 : " + f.getCanonicalPath());

		System.out.println("****count of the files: " + count);

	}

}
