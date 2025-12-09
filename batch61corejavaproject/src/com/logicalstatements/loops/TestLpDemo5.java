package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to print Math table ..? 
//input : 5 up to 20 
//output : 
//5*1= 5
//5*2= 10
//5*3= 15
//5*4= 20
//---------
//--------
//5 * 20 = 100
public class TestLpDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Which number you want proceed for : ");
		int n = sc.nextInt();

		System.out.println("Up to where you want proceed for : ");
		int n1 = sc.nextInt();

		createMathTable(n, n1);

	}

	//5 * 1 = 5 
	static void createMathTable(int a, int b) {

		for (int i = 1; i <= b; i++) {
			System.out.println(a + " * " + i + " = " + a*i);
		}

	}

}
