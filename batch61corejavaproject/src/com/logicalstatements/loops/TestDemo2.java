package com.logicalstatements.loops;

//WAP to swap the elements without using temp variable ..?
public class TestDemo2 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;

		a = a + b;// 30
		b = a - b;// 30 -20 = 10
		a = a - b;// 30-10 = 20

		System.out.println("A value : " + a);// 10 --> 20
		System.out.println("B value : " + b);// 20 --> 10

	}

}
