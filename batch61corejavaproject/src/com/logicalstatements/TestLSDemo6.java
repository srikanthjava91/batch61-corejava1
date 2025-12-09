package com.logicalstatements;

import java.util.Scanner;

//WAP to print Cricketer Name based on the Jersey number using switch cases.?
public class TestLSDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Jersey number : ");
		int jno = sc.nextInt();

		switch (jno) {
		case 7:
			System.out.println("MSD ");
			System.out.println("MSD ");
			System.out.println("MSD ");
			break;
		case 18:
			System.out.println("Virat Kohli");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			break;
		case 1:
			System.out.println("K L Rahul");
			break;
		case 77:
			System.out.println("Gill");
			break;
		case 99:
			System.out.println("Ashwin");
			break;
		case 10:
			System.out.println("Sachin");
			break;
		default:
			System.out.println("The given Jersey is not my favourite !!");
		}

	}

}
