package com.java8features;

interface In3 {
	int addition(int i, int j);

	default void method3() {
		System.out.println("Hello  method3");
	}
}

public class TestJ8Demo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		In3 i3 = (i, j) -> {
			return i + j;
		};
		i3.addition(10, 20);
		i3.method3();
	}
}
