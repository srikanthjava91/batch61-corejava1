package com.java8features02;

import java.util.function.Function;

public class TestJ8Demo12 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Function<Integer, Integer> f1 = (a) -> a * a;
		System.out.println(f1.apply(10));

		Function<String, Integer> f2 = s -> s.length();
		System.out.println(f2.apply("Javaissimple"));

		Function<String, String> f3 = s -> s.toUpperCase();
		System.out.println(f3.apply("SrikanthJava"));

		Function<String, Boolean> f4 = s -> s.contains("va");
		System.out.println(f4.apply("java"));

		Function<Integer, Boolean> f5 = i -> i % 2 == 0;
		System.out.println(f5.apply(10));

	}
}
