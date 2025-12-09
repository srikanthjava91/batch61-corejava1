package com.fileio;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TestFileDemo8 {

	public static void main(String[] args) throws FileNotFoundException {
		System.out.println("main method started !");
		TestFileDemo8 t7 = new TestFileDemo8();

		PrintWriter pw = new PrintWriter("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\krishna1.txt");
		char[] ch = { 'A', 'B', 'C' };

		pw.println();
		pw.println(true);
		pw.println('C');
		pw.println(100);
		pw.println(9972677655L);
		pw.println(5.9F);
		pw.println(875764654768.00);
		pw.println("Hello Good morning");
		pw.println(ch);
		pw.println(t7);

		pw.flush();

	}

}
