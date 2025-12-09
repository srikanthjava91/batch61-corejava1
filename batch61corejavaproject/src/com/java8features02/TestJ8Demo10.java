package com.java8features02;

import java.util.function.Predicate;

public class TestJ8Demo10 {

	public static void main(String[] args) {

		Predicate<Integer> p1 = (a) -> a % 2 == 0;
		System.out.println("Is Even : " + p1.test(10));
		System.out.println("Is Even : " + p1.test(99));
		System.out.println("Is Even : " + p1.test(23));

		Predicate<String> p2 = (s) -> s.contains("A");
		System.out.println(p2.test("Srikanth"));
		System.out.println(p2.test("Java"));

	}

}
