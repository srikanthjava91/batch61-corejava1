package com.logicalstatements.loops;

// WAP to print even and odd numbers 0 to 100..?
public class TestLpDemo4 {

	public static void main(String[] args) {
		printEven();
		printOdd();

	}

	static void printOdd() {
		System.out.println("odd numbers");

		for (int i = 0; i <= 100; i++) {
			if (i % 2 != 0) {
				System.out.print(i + " ");
			}

		}
	}

	static void printEven() {
		System.out.println("Even numbers : ");
		for (int i = 0; i <= 100; i++) {
			if (i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
	}
}
