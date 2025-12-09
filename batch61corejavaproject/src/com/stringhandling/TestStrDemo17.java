package com.stringhandling;

public class TestStrDemo17 {

	public static void main(String[] args) {

		String str1 = String.join("@", "Abhishek", "Gill", "Tilak", "Dube", "Kuldeep");
		System.out.println(str1);

		String[] names = str1.split("@", 4);
		for (String name : names) {
			System.out.println(name);
		}

	}

}
