package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print the Reverse number a give number ..? 
//WAP to check whether the given number is Palindrome or not ..? 

//input : 123 
//output : 321 
public class TestLPDemo16 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();// 123

		int re = findReverse(num);
		System.out.println("Reverse value of a given number : " + re);

		if (num == re) {
			System.out.println("The given number is PalinDrome");
		} else {
			System.out.println("The given number is not a PalinDrome");
		}

	}

	static int findReverse(int num) {
		int rev = 0;// 3 32 321
		int r = 0;
		int temp = num;

		while (num != 0) {
			r = num % 10;// 123%10 --> 3, 12%10 --> 2. 1%10 --> 1
			rev = rev * 10 + r;
			num = num / 10;// 123/10 --> 12, 12/10 --> 1 --> 1/10 = 0
		}

		return rev;
	}

}
