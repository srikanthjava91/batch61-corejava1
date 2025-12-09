package com.stringhandling;

public class TestStrDemo6 {

	public static void main(String[] args) {
		String str = "Java is simple";
		System.out.println(str.codePointAt(10));// 109
		System.out.println(str.codePointBefore(1));
		System.out.println(str.codePointCount(0, 5));

		// Compares two strings lexicographically.
		String name1 = "Advaith";// 100
		String name2 = "Abhigna";// 98
		System.out.println(name2.compareTo(name1));

		String name3 = "Srikanth sri";// 104
		String name4 = "Srikanth";// 97
		System.out.println(name3.compareTo(name4));// -5

		String name5 = "Abhi";// 65
		String name6 = "abhi";// 97
		System.out.println(name5.compareTo(name6));//
		System.out.println(name5.compareToIgnoreCase(name6));//0

	}

}
