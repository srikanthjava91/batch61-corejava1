package com.stringhandling;

public class TestStrDemo8 {

	public static void main(String[] args) {
		System.out.println("main method strated");

		int[] a = { 10, 20, 30 };
		System.out.println(a);// Address of the object

		char[] ch = { 'A', 'B', 'C' };
		String s = String.copyValueOf(ch);
		System.out.println(s);// ABC

		String[] names = { "Gill", "Abhishek", "Tilak", "SKY", "Dubee", "Pandya", "Kuldeep", "Akshar", "Bhumra",
				"Varun" };

		for (String name : names) {
			if (name.toLowerCase().contains("ee")) {
				System.out.println(name.toUpperCase());
			}
		}

	}
}
