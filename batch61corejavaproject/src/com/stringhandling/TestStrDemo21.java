package com.stringhandling;

//String Literal is possible only for String but not for any other objects.

public class TestStrDemo21 {

	public static void main(String[] args) {

		// Immutable
		String s = "Srikanth";
		s.concat("Java");
		System.out.println(s);

		// Mutable
//		StringBuffer s1 = "Abhishek";//Type mismatch: cannot convert from String to StringBuffer
		StringBuffer s1 = new StringBuffer("Abhishek");
		s1.append("Sharma");
		System.out.println(s1);

		// Mutable
//		StringBuffer s1 = "Abhishek";//Type mismatch: cannot convert from String to StringBuffer
		StringBuilder s2 = new StringBuilder("Shybhman");
		s2.append("Gill");
		System.out.println(s2);

	}

}
