package com.java8features02;

interface Interf1 {
	public int product(int a, int b);
}

public class TestJ8Demo9 {

	public static void main(String[] args) {
		System.out.println("main method starte d");

//		Interf1 i1 = () -> return a*b;//Invalid 
//		Interf1 i2 = (a,b)-> return a*b;
//		Interf1 i2 = (int a,int b)-> return a*b;
		Interf1 i4 = (a, b) -> a * b;
		System.out.println(i4.product(10, 20));

	}
}
