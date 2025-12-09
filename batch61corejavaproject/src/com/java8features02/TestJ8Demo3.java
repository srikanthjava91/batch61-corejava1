package com.java8features02;

@FunctionalInterface
interface TestIn3 {
	void addition(int a, int b);
}

public class TestJ8Demo3 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		TestIn3 t3 = (i1, i2) -> System.out.println(i1 + i2);// 60
		t3.addition(10, 50);
	}
}
