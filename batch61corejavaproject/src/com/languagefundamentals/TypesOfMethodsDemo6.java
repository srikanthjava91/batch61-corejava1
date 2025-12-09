package com.languagefundamentals;

import java.util.Scanner;

public class TypesOfMethodsDemo6 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started !");
		TypesOfMethodsDemo6 t = new TypesOfMethodsDemo6();

		int sum = t.addition();
		int sub = t.subtraction();
		String name = t.getName();
		char c = t.getGen();
		double d = t.getSal();

		System.out.println("sum of two numbers : " + sum);
		System.out.println("subtraction : " + sub);
		System.out.println("name : " + name);
		System.out.println("Gen : " + c);
		System.out.println("sal : " + d);
		System.out.println("main method ended !");

	}

	public char getGen() {
		return 'M';
	}

	int subtraction() {
		return 100 - 90;
	}

	int addition() {
		int sum = 0;

		sum = 1000 + 2000;

		return sum;
	}

	String getName() {
		System.out.println("Enter your name : ");
		String name = sc.next();
		return name;
	}

	double getSal() {
		System.out.println("Enter your salary : ");
		double sal = sc.nextDouble();
		return sal;
	}

}
