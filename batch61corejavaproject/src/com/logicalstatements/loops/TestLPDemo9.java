package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLPDemo9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();

		int fact = findFactorial(n);
		System.out.println("Factorial of a given number is : " + fact);
	}

	private static int findFactorial(int n) {
		if (n == 0 || n==1) {
			return 1;
		} else {
			return n * findFactorial(n - 1);
		}
	}

}
