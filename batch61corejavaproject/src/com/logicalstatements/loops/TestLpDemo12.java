package com.logicalstatements.loops;

import java.util.Scanner;

//) WAP to check the given number Prime or not ..? 
public class TestLpDemo12 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check Prime or not :");
		int n = sc.nextInt();

		boolean status = isPrime(n);

		if (status) {
			System.out.println("The given number is Prime ");
		} else {
			System.out.println("The given number is not a prime");
		}

	}

	static boolean isPrime(int n) {
		boolean status = true;

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}

		return status;
	}
}
