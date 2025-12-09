package com.stringhandling;

public class TestStrDemo20 {

	public static void main(String[] args) {

		// For converting any data type to String we will use
		// int to String
		int i = 100;
		System.out.println(i + 200);// 300
		String i2 = String.valueOf(i);
		System.out.println(i2 + 200);// 100200

		// String to int
		String i1 = "100";
		int i1a = Integer.parseInt(i1);
		System.out.println(i1a + 200);// 300

		String str1 = "Java is simple in Vcube";
		String s1 = "Srikanth";
		char[] ch = s1.toCharArray();
		for (char c : ch) {
			System.out.print(c + " ");
		}

		System.out.println();
		System.out.println(s1.substring(3));// kanth
		System.out.println(str1.substring(1, 5));// ava
		System.out.println(str1.subSequence(1, 5));// ava
	}
}
