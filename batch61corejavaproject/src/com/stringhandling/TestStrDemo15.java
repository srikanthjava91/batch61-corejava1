package com.stringhandling;

public class TestStrDemo15 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		String str1 = "";
		String str2 = null;
		String str3 = "          ";

		System.out.println(str3.isEmpty());// false
		System.out.println(str3.isBlank());// true
		System.out.println("*************************");
//		System.out.println(str2.isEmpty());//NPE
//		System.out.println(str2.isBlank());//NPE

		System.out.println("*************************");
		// Returns true if, and only if, length() is 0
		System.out.println(str1.isEmpty());// true

		// Returns true if the string is empty or
//		contains only white space codepoints, otherwise false.
		System.out.println(str1.isBlank());// true

//		System.out.println(str1 == str2);//false
//		System.out.println(str1 == str3);//false
//		System.out.println(str2 == str3);//false

	}

}
