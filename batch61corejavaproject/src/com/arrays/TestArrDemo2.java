package com.arrays;

import java.util.Scanner;

//Decimal to Binary
public class TestArrDemo2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();// 34

		decimalToBinary(n);//

	}

	static void decimalToBinary(int n) {
		int[] arr = new int[20];
		int r = 0;
		int a = 0;

		while (n != 0) {
			r = n % 2;// 34%2 = 0 1 0 0 0 1
			arr[a] = r;
			a++;
			n = n / 2;
		}

		// Representation Array Reverse
		for (int i = a - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
