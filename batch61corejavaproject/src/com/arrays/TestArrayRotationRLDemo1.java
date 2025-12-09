package com.arrays;

import java.util.Scanner;

public class TestArrayRotationRLDemo1 {

	// 0 1 2 3 4 5
	// 10 20 30 40 50 60
	static void reverseArray(int[] arr, int start, int end) {

		int temp = 0;

		while (start < end) {
			temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;

		}

	}

	static void rotateArray(int[] arr, int r) {
		int s = 0;
		int e = arr.length - 1;// 5

		// step1 : Reverse the Entire Array
		reverseArray(arr, s, e);

		// Step2: Reverse the 1st Half of the Array
		reverseArray(arr, s, r - 1);

		// Step3 : Reverse the 2nd Half of the Array
		reverseArray(arr, r, e);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many times you want to Rotate");

		int r = sc.nextInt();
		int arr[] = { 10, 20, 30, 40, 50 };

		// Call the Rotate Array Method
		rotateArray(arr, r);

		System.out.println("After Rotation : ");
		for (int a : arr) {
			System.out.print(a + " ");
		}

		sc.close();
	}
}
