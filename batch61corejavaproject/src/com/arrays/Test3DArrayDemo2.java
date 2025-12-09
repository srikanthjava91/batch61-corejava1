package com.arrays;

public class Test3DArrayDemo2 {

	public static void main(String[] args) {

		int[][][] num = { 
				{ {3,4,5,6,7},{7,8},{2,3},{7,9,9} }, 
				{ {3,4,5,6,7},{7,8},{2,3},{7,9,9} },
				{ {3,4,5,6,7},{7,8},{2,3},{7,9,9} },
				{ {3,4,5,6,7},{7,8},{2,3},{7,9,9} }
		};
		
		for(int[][] n2:num) {
			for(int [] n1:n2) {
				for(int n:n1) {
					System.out.print(n + " ");
				}
				System.out.println();
			}
			System.out.println();
		}
		
		
		System.out.println(num);

		int[][] arr = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		System.out.println(arr);
		for (int[] a1 : arr) {
			for (int a : a1) {
				System.out.print(a + " ");
			}
			System.out.println();
		}
	}
}
