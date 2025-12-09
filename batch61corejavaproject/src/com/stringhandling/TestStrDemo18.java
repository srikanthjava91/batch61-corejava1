package com.stringhandling;

//length vs length() vs size()
public class TestStrDemo18 {

	public static void main(String[] args) {

		String s3 = "                Hello          Good afternoon       ";
		// with all leading and trailing space removed
		System.out.println(s3.trim());
		System.out.println(s3.replaceAll("\s", ""));

		String s1 = "Java is simple 123";
		System.out.println(s1.replace('a', 'A'));
		System.out.println(s1.replace("\\d", "tttt"));

		String s2 = "Hyderabad-1 KPHB Road number-2";
		System.out.println(s2.replaceAll("\\d", "OOO"));

		String str1 = "Hello Good afternoon & Good day ";
		System.out.println(str1.lastIndexOf('o'));
		System.out.println(str1.lastIndexOf('o', 10));
		System.out.println(str1.toLowerCase().lastIndexOf("good"));
		System.out.println(str1.length());

	}

}
