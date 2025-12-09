package com.stringhandling;

import java.util.Scanner;

//Q) WAP to print String in a Reverse Order using gteBytes() method.?
public class TestStrDemo10 {

	public static void main(String[] args) {

		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.next();

		byte[] arrB = str.getBytes();

		int temp = 0;

		for (int i = 0; i < arrB.length / 2; i++) {
			temp = arrB[i];
			arrB[i] = arrB[arrB.length - 1 - i];
			arrB[arrB.length - 1 - i] = (byte) temp;
		}

		for (byte b : arrB) {
			System.out.print((char) b + " ");
		}

	}

}
