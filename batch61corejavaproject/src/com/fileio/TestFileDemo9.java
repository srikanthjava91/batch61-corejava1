package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable {

	private static final long serialVersionUID = 1L;
	String userrname = "Aditya";
	transient String password = "Aditya12345";
}

public class TestFileDemo9 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		System.out.println("main method started !!");

//		******************
//		Serialization 
//		******************
		Employee emp = new Employee();
		FileOutputStream fos = new FileOutputStream("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\test.ser");
		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(emp);
		}

//		******************
//		De-Serialization 
//		******************

//		System.out.println("main method started ");
//
//		FileInputStream fis = new FileInputStream("C:\\Users\\srknt\\Srikanth Java\\test\\sri5\\test.ser");
//		try (ObjectInputStream ois = new ObjectInputStream(fis)) {
//			Employee obj = (Employee) ois.readObject();
//
//			System.out.println(obj.userrname);
//			System.out.println(obj.password);
//		}

	}
}
