package com.logicalstatements.loops;

//WAP to swap the elements using temp ..? 
public class TestDemo1 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		int temp = 0;

		temp = a;
		a = b;
		b = temp;

		System.out.println("A value : " + a);// 10 --> 20
		System.out.println("B value : " + b);// 20 --> 10

	}
}
