package com.logicalstatements.loops;

import java.util.Scanner;

//WAP for Fibonacci Series ..? 
//input  ; 10 
// 0 1 1 2 3 5 8 13 21 34 
public class TestLPDemo10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();

		findFibonacci(n);
	}

	static void findFibonacci(int n) {

		int n1 = 0;
		int n2 = 1;
		int n3 = 0;

		System.out.print(n1 + " ");
		System.out.print(n2 + " ");
		for (int i = 1; i <= n; i++) {
			n3 = n1 + n2;
			System.out.print(n3 + " ");
			n1 = n2;
			n2 = n3;
		}

	}

}
