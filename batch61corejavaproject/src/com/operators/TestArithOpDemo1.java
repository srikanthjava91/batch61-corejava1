package com.operators;

import java.util.Scanner;

public class TestArithOpDemo1 {

	public static void main(String[] args) {

		String s = "Srikanth";
		String s1 = "java";
		System.out.println(s + s1);// concatenation

		byte b1 = 10;
		byte b2 = 20;

		// Type mismatch: cannot convert from int to byte
		byte b3 = (byte) (b1 + b2);
		System.out.println("b3 value " + b3);

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int a = sc.nextInt();// 109

		System.out.println("Enter another number : ");
		int a1 = sc.nextInt();// 10

		// BODMAS
		// String with anything will be String only
		System.out.println("addition od two numbers : " + (a + a1));
//		The operator - is undefined for the argument type(s) String, int
//		System.out.println("Subtraction of two numbers : " + a1 - a);
		System.out.println("Subtraction of two numbers : " + (a1 - a));
		System.out.println("multiplication of two numbers : " + a * a1);
//		10 --> 10)109(10
//					100
//					----
//					9
		System.out.println("Division of two numbers  :" + a / a1);// 10
		System.out.println("Modulus of two numbers  :" + a % a1);// 9

	}

}
