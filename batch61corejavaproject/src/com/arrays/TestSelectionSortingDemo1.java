package com.arrays;

public class TestSelectionSortingDemo1 {

	public static void main(String[] args) {

		int[] arr = { 50, 40, 20, 30, 6, 10 };
		int temp;

		for (int i = 0; i < arr.length; i++) {
			int min = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {
					min = j;// 4
				}
			}

			temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;

		}

		System.out.println("After Sorting : ");
		for (int a : arr) {
			System.out.print(a + " ");
		}

	}
}
