package com.stringhandling;

public class TestStrDemo2 {

	public static void main(String[] args) {

		// 1 object
		String s1 = "Srikanth";

		// 1 object
		String s2 = "Java";

		// 1 object
		String s3 = new String("Srikanth");

		// 0 objects
		String s4 = "Srikanth";

		System.out.println(s1 == s3);// false
		System.out.println(s1 == s4);// true

		String s5 = s4;
		System.out.println(s5);

		System.out.println("***********");
		System.out.println(s1 == s5);
		System.out.println(s4 == s1);
		System.out.println(s4 == s5);

	}

}
