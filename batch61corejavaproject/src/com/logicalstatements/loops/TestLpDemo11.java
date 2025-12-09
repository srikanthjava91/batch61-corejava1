package com.logicalstatements.loops;

//Q) WAP to print first 100 prime numbers ..? 
//Prime numbers are natural numbers greater than 1 that have 
//exactly two distinct positive divisors: 1 and themselves.
public class TestLpDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		for (int i = 1; i <= 100; i++) {
			if (checkPrime(i)) {
				System.out.print(i + " ");
			}

		}
	}

	static boolean checkPrime(int n) {
		boolean status = true;

		if (n == 1) {
			status = false;
			return status;
		}

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}

		return status;
	}

}
