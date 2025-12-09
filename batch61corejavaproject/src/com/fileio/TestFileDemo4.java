package com.fileio;

import java.io.FileReader;
import java.io.IOException;

//WAP to read the content from a file to the console.
public class TestFileDemo4 {

	public static void main(String[] args) throws Exception {
		FileReader fr = new FileReader("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\Anand.txt");
		int i = fr.read();

		while (i != -1) {
			System.out.print((char) i);
			Thread.sleep(100);
			i = fr.read();
		}

		fr.close();

	}
}
