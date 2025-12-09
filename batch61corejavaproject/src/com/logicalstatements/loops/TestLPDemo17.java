package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to find the Give number Armstrong number or not ..? 
//An Armstrong number (also known as a Narcissistic number) 
//is a number that is equal to the "sum of its own digits 
//each raised to the power of the number of digits." 

//For example, 153 is an Armstrong number because (1^3 + 5^3 + 3^3 = 153).

// 153 -> 3 --> 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153 
// 370 -> 3  --> 3^3 + 7^3 + 0  = 27 + 343 = 370 
// 371 -> 3  --> 3^3 + 7^3 + 1 = 27 + 343 + 1 = 371 

//1634 -> 4 --> 1^4 + 6^4 + 3^4 + 4^4 = 1634 

public class TestLPDemo17 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check armstrong ");
		int n = sc.nextInt();// 153

		boolean status = isArmStrong(n);

		if (status) {
			System.out.println("The Given number is Armstrong : ");
		} else {
			System.out.println("The Given number is not an armstrong ");
		}

	}

	static boolean isArmStrong(int n) {
		boolean status = false;
		int sumP = 0;
		int r = 0;
		int temp = n;

		String str = Integer.toString(n);// 1634
//		String str = String.valueOf(n);// 1634
		int digitCount = str.length();// 4

//		String to numbers
//		int i = Integer.parseInt("123");
//		long l = Long.parseLong("456");

		while (n != 0) {
			r = n % 10;// 153%10 --> r=3,15%10 --> r= 5, 1%10 --> 1
//			sumP = sumP + r * r * r;// sumP = 0 + 27, sumP = 27 + 125, sumP =152 +1
			sumP += (int) Math.pow(r, digitCount);
			n = n / 10;// 153/10 --> n =15, 15/10 -> n=1, 1/10 --> n=0
		}

		System.out.println("Sum of the Powers : " + sumP);

		if (sumP == temp) {
			status = true;
		}

		return status;

	}
}
