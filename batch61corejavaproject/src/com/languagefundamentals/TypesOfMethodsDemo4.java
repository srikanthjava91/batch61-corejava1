package com.languagefundamentals;

import java.util.Scanner;

//Note : In Java, If we want to create an Object, 
//the class must contains a constructor.

//If the class does not contains any other constructor 
//then Java Compiler will create the default constructor.

class Monkey {

}

public class TypesOfMethodsDemo4 {

	static void add(float f, float f1) {
		float sum = f + f1;
		System.out.println("sum of two numbers : " + sum);
	}

	public static void main(String[] args) {

//		Monkey m = new Monkey();
//		String s = new String();
//		TypesOfMethodsDemo4 t4 = new TypesOfMethodsDemo4();
//		The constructor Scanner() is undefined
//		Scanner sc = new Scanner();

		System.out.println("main method strated !");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		float a = sc.nextFloat();

		System.out.println("enter b number : ");
		float b = sc.nextFloat();

		add(a, b);

		System.out.println("main method ended !");

	}

}
