package com.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileDemo6 {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\krishna.txt");
		FileReader fr = new FileReader(f);
		BufferedReader br = new BufferedReader(fr);

		String s = br.readLine();

		while (s != null) {
			System.out.println(s);
			s = br.readLine();
		}

		br.close();
		fr.close();
	}
}
