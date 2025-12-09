package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a value : ");
		int a = sc.nextInt();

		System.out.println("Enter b value : ");
		int b = sc.nextInt();

		System.out.println("Enter c value : ");
		int c = sc.nextInt();

		if (a > b && a > c) {
			System.out.println("a is Big ");
		} else if (b > c && b > a) {
			System.out.println("b is big");
		} else if (c > a && c > b) {
			System.out.println("c is big !");
		}else {
			System.out.println("all are might be same ");
		}

	}

}
