package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Jersey number : ");
		int jno = sc.nextInt();

		switch (jno) {

		case 7 -> {
			System.out.println("MSD");
			System.out.println("MSD");
			System.out.println("MSD");
		}
		case 18 -> System.out.println("Virat");
		case 45 -> System.out.println("Rohit");
		case 8 -> System.out.println("Jaddu");
		case 77 -> System.out.println("Gill");
		default -> System.out.println("The given Jersey is not my favourite !!");
		}
	}
}
