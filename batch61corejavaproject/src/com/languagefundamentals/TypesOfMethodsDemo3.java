package com.languagefundamentals;

//WAP to calculate some value using methods.
//byte short int long float double 
public class TypesOfMethodsDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		// Call by values
		addition(10, 25, 65);
		subtraction(100.5, 150.7);
		multiplication(10, 10, 10);
		division(47, 9);
		modulus(47, 9);

		System.out.println("main method ended !");

	}

	static void addition(int a, int b, int c) {
		System.out.println(a + b + c);
	}

	static void subtraction(double i, double j) {
		System.out.println(j - i);
	}

	static void multiplication(int a, double d, double d1) {
		System.out.println(a * d * d1);
	}

	static void division(double d, int a) {
		System.out.println(d / a);
	}

	static void modulus(double d1, double d2) {
		System.out.println(d1 % d2);
	}

}
