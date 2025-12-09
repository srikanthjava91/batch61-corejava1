package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to check the given number is perfect or not ..? 
public class TestLpDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a number : ");
		int n = sc.nextInt();// 6

		boolean status = isPerfect(n);

		if (status) {
			System.out.println("The given number is perfect ");
		} else {
			System.out.println("The given number is not perfect ");
		}

	}

	private static boolean isPerfect(int n) {
		boolean status = false;
		int sum = 0;

		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}

		if (sum == n) {
			status = true;
		}

		return status;
	}

}
