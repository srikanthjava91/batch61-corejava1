package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to convert Decimal to Binary ..? 
//input : 25 
//output : 11001 

//input : 19 
//output : 10011
public class TestLPDemo18 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number toconvert to Binary ");
		int n = sc.nextInt();// 25

		convertDecimalToBinary(n);

	}

	static void convertDecimalToBinary(int n) {

		int[] arr = new int[100];
		int r = 0;
		int i = 0;

		while (n != 0) {
			r = n % 2;// 25%2 --> 1
			arr[i] = r;
			i++;
			n = n / 2;
		}

		for (int j = i - 1; j >= 0; j--) {
			System.out.print(arr[j] + " ");
		}

	}

}
