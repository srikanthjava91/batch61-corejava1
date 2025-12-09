package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to find factorial of given number using for loop ..? 
//input is : 4! 
// 4 * 3 *2 *1 = 24
//output should be: 24 

//input is : 6! 
//6 * 5 * 4 * 3*2 *1 
//output should be : 720 

public class TestLPDemo8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();

		findFactorial(n);

	}

	static void findFactorial(int n) {
		int fact = 1;
		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial of a given number is : " + fact);
	}
}
