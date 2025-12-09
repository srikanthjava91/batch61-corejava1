package com.java8features02;

import java.util.function.Supplier;

public class TestJ8Demo16 {

	public static void main(String[] args) {

		Supplier<String> s1 = () -> "Hello";
		System.out.println(s1.get());

		Supplier<Integer> s2 = () -> {
			int a = 100;
			int b = 200;
			int c = a + b;
			return c;
		};

		System.out.println(s2.get());

	}

}
