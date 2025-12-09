package com.fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileDemo7 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started !");

		FileWriter fw = new FileWriter("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\krishna.txt", true);
		BufferedWriter bw = new BufferedWriter(fw);

		bw.write(97);
		bw.newLine();
		bw.write(112);
		bw.newLine();
		bw.write('A');
		bw.newLine();
		bw.write('B');
		bw.newLine();
		bw.write('C');

		bw.flush();
		bw.close();
		fw.close();

		System.out.println("main method ended !");

	}

}
