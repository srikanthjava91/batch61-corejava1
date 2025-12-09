package com.stringhandling;

public class TestStrDemo14 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		String s1 = "Srikanth";
		String s2 = "Srikanth";

		System.out.println(s1 == s2);

		String s3 = new String("Java");
		String s4 = "Java";

		// Returns a canonical representation for the string object.
		s3 = s3.intern();

		s4 = s4.intern();
		System.out.println(s3 == s4);

	}

}
