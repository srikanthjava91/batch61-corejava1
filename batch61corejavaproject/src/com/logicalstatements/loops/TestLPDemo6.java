package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to find factors of given number..? 
//input : 6 
//output : 1 2 3 6 

//input : 9 
//output : 1 3 9 

//input : 28 
//output : 1 2 4 7 14 28 

//input 12 : 
//output : 1 2 3 4 6 12 
public class TestLPDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a number : ");
		int n = sc.nextInt();// 6

		findFactors(n);
		System.out.println();
		System.out.println("main method ended !!");
	}

	static void findFactors(int n) {

		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println(n);
	}
}
