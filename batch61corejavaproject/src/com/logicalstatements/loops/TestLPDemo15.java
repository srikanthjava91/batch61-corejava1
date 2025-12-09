package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print sum of the digits from a given number..?
//input : 547
//output  : 16 

public class TestLPDemo15 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();// 345
		int sum = 0;// 5 9 12
		int r = 0;

		while (num != 0) {
			r = num % 10;// 345%10 --> 5, 34%10 --> 4, 3%10 --> 3
			sum = sum + r;// 5+ 4 = 9 +3 = 12
			num = num / 10;// 345/10 --> 34, 34/10 --> 3 --> 3/10 --> 0
		}
		
		System.out.println("Sum of all the digits is : " + sum);

	}

}
