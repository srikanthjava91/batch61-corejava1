package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class TestFileDemo10 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

//		******************
//		De-Serialization 
//		******************

		System.out.println("main method started ");

		FileInputStream fis = new FileInputStream("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\test.ser");
		try (ObjectInputStream ois = new ObjectInputStream(fis)) {
			Employee obj = (Employee) ois.readObject();

			System.out.println(obj.userrname);
			System.out.println(obj.password);
		}

	}

}
