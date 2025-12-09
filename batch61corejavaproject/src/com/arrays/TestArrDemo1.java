package com.arrays;

public class TestArrDemo1 {

	public static void main(String[] args) {
		// Declaration = Creation
		int[] ages = new int[7];// 0 1 2 3 4 5 6

		// Initialization
		ages[0] = 21;
		ages[1] = 22;
		ages[2] = 23;
		ages[3] = 22;
		ages[4] = 24;
		ages[5] = 25;
		ages[6] = 26;

		for (int age : ages) {
			System.out.println(age);
		}

//		// Array Representation
//		for (int i = 0; i < ages.length; i++) {
//			System.out.print(ages[i] + " ");// 21 22 23 22 23 22 21
//		}
//
//		System.out.println();
//
//		// Representation Array Reverse
//		for (int i = ages.length - 1; i >= 0; i--) {
//			System.out.print(ages[i] + " ");// 21 22 23 22 23 22 21
//		}

	}

}
