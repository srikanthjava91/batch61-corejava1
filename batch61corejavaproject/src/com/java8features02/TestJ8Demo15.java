package com.java8features02;

import java.util.function.Consumer;

public class TestJ8Demo15 {

	public static void main(String[] args) {

		Consumer<Integer> c1 = (i) -> System.out.println(i * 2);
		c1.accept(10);

		Consumer<String> c2 = s -> {
			System.out.println(s.toLowerCase());
			System.out.println(s.toUpperCase());
			System.out.println(s.charAt(5));
		};

		c2.accept("Srikanth");

	}
}
