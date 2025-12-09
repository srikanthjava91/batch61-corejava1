package com.Exceptionhandling;

public class TestExDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		int[] arr = null;
		try {
			arr = new int[4];// 0 1 2 3
			arr[0] = 101;
			arr[3] = 102;
			arr[4] = 105;
		} catch (ArrayIndexOutOfBoundsException i) {
			i.printStackTrace();
		}

		for (int a : arr) {
			System.out.println(a);
		}

		System.out.println("main method ended ");
	}
}
