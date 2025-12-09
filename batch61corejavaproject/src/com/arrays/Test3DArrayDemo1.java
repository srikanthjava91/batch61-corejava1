package com.arrays;

public class Test3DArrayDemo1 {

	public static void main(String[] args) {

		// 0 1 2 0 1 2 0 1 2
		int[][][] arr2 = new int[3][3][3];

//		000 001  002
//		010 011  012 
//		020 021  022

//		100 101 102 
//		110 111 112 
//		120 121 122

//		200 201 202 
//		210 211 212 
//		220 221 222

		arr2[0][0][0] = 100;
		arr2[1][1][1] = 500;
		arr2[2][2][2] = 700;

		for (int[][] a2 : arr2) {
			for (int[] a1 : a2) {
				for (int a : a1) {
					System.out.print(a + " ");
				}
				System.out.println();
			}
			System.out.println();
		}

//		for (int i = 0; i < arr2.length; i++) {
//			for (int j = 0; j < arr2[i].length; j++) {
//				for (int k = 0; k < arr2[i][j].length; k++) {
//					System.out.print(arr2[i][j][k] + " ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}
	}
}
