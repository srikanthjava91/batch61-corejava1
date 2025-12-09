package com.languagefundamentals;

import java.util.Scanner;

public class TypesOfMethodsDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int n = sc.nextInt();// 5

		System.out.println("Enter another number :");
		int n1 = sc.nextInt();// 10

		boolean isEvn = checkEvenOrNot(n, n1);
//		int count = checkEvenOrNot(n, n1);
		System.out.println("Is The Given number Even ..? " + isEvn);

//		if(count >0) {
//			System.out.println("The given number is EVen !");
//		}else {
//			System.out.println("The given number is not EVen !");
//		}

	}

	static boolean checkEvenOrNot(int num, int num2) {

//		int count =0;
		boolean status = false;
		if ((num * num2) % 2 == 0) {
//			count++;
			status = true;
		}
		return status;

//		return (num+num2) % 2 == 0;
	}

}
