package com.languagefundamentals;

import java.util.Scanner;

public class TypesOfMethodsDemo9 {

	public static void main(String[] args) {

		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n1 = sc.nextInt();// 5

		System.out.println("Enter another number :");
		int n2 = sc.nextInt();// 10

		int sum = addition(n1, n2);
		int diff = subtraction(n1, n2);
		int div = division(n1, n2);
		int mul = multiplication(n1, n2);
		int rem = modulus(n1, n2);

		System.out.println("SUm of two numbers : " + sum);
		System.out.println("Diff of two numbers : " + diff);
		System.out.println("Multiplication  of two numbers : " + mul);
		System.out.println("Division of two numbers : " + div);
		System.out.println("rem of two numbers : " + rem);

	}

	private static int modulus(int n1, int n2) {

		return n1 % n2;
	}

	private static int multiplication(int n1, int n2) {
		return n1 * n2;
	}

	private static int division(int n1, int n2) {
		return n1 / n2;
	}

	private static int subtraction(int n1, int n2) {
		return n1 - n2;
	}

	private static int addition(int n1, int n2) {
		return n1 + n2;
	}

}
