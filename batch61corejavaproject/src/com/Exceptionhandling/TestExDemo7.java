package com.Exceptionhandling;

import java.util.Scanner;

public class TestExDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int n = sc.nextInt();

		try {
			System.out.println("in try");
			System.out.println(n / 0);

		} catch (Exception e) {
			System.err.println("in catch");

		} finally {
			System.out.println("in finally");
			sc.close();
		}

		System.out.println("main method ended ");
	}

}
