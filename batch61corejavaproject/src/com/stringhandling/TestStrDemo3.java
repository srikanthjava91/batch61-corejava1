package com.stringhandling;

public class TestStrDemo3 {

	String str1 = new String("Deepak");

	static String str2 = new String("Vcube");
	static String str3 = "Deepak";// String Literals will store it in Method Area of SCP
	String str4 = "Sriaknth"; // String Literals will store it in Heap area os SCP

	public static void main(String[] args) {
		System.out.println("main method started ");
		// 1 object
		String s1 = "Java";

		// 0 objects
		String s2 = "Java";

		// 1 object
		String s3 = new String("Java");
		// 1 object
		String s4 = new String("Java");

		// 2 object
		String s5 = new String("Srikanth");
		String s6 = "Srikanth";
		String s7 = "Srikanth";

		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);

		System.out.println(s1 == s2);
		System.out.println(s3 == s4);
		System.out.println(s5 == s7);

	}

}
