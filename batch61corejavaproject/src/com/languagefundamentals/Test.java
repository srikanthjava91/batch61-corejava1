package com.languagefundamentals;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {

		hello(0);

	}

	private static void hello(int a) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number ");
		a = sc.nextInt();
		
		System.out.println("Hello A : " + a);

	}

}
