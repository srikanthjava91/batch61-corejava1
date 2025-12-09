package com.operators;

public class TestAssignmentOpDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		int a = 10;
		System.out.println(a);

		int x = 5;
		x += a;// x = x+a --> 15

		// LHS is always a variable, RHS is a value
//		x = x + 4.5;// CE // Type mismatch: cannot convert from double to int
		x = (int) (x + 4.5);// 19
		x += 4.5;// x = x+ 4.5 --> 19

		System.out.println("x value :" + x);// 19 --> 23

		double a1 = 10;
//		a1 = a1 + 5.6;
		a1 -= 5;// a1 = a-5
		System.out.println(a1);// 5

		a1 *= 5; // a1 = a1*5
		System.out.println(a1);// 25

		a1 /= 2;// a1 = a1/2
		System.out.println(a1);// 12.5

		a1 %= 3;// a1 = a1%3
		System.out.println(a1);// 0.5

	}

}
