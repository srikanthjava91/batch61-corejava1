package com.operators;

public class TestRelationalOpDemo1 {

	public static void main(String[] args) {
		long a = 10;
		long b = 100000;
		long c = 10;

		// The operator > is undefined for the argument type(s)
//		java.lang.String, java.lang.String
//		System.out.println("Srikanth" > "Java");
		System.out.println("srikanth" == "srikanth"); 
		System.out.println("java".equals("Java"));

		System.out.println(a == b);// false
		System.out.println(a == c);// true
		System.out.println(a != b);// true
		System.out.println(a != c);// false

		System.out.println("********************");
		System.out.println(a < b); // true
		System.out.println(a <= c);// true

		System.out.println(a > c);// false
		System.out.println(a >= c);// true

	}

}
