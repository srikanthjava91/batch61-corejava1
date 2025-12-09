package com.fileio;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileDemo5 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started ");
//		FileWriter fw = new FileWriter("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\sai1.txt");

		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\krishna.txt");
		FileWriter fw = new FileWriter(f);
		fw.write(65);
		fw.write('\n');
		fw.write(100);
		fw.write('\n');
		fw.write('B');
		fw.write('\n');
		fw.write("Hello");
		fw.write('\n');
		fw.write("Good morning");
		fw.flush();
		
		fw.close();
		

	}

}
