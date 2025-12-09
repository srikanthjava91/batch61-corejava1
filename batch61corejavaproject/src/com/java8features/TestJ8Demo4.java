package com.java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TestJ8Demo4 {

	public static void main(String[] args) {

		Predicate<Integer> p1 = i -> i % 2 == 0;
		System.out.println(p1.test(10));// true
		System.out.println(p1.test(9));// false

		Predicate<String> s1 = s -> s.contains("ant");
		System.out.println(s1.test("Srikanth"));// true

		System.out.println("*****************");
		Function<Integer, Integer> f1 = (i1) -> i1 * i1 * i1;
		System.out.println(f1.apply(10));

		Function<String, Integer> f2 = (s2) -> s2.length();
		System.out.println(f2.apply("Javaissimple and java8 is more simple "));

		System.out.println("*************");
		Consumer<String> c1 = (s3) -> {
			System.out.println(s3.toUpperCase());
		};
		c1.accept("SrikanthJava");

		System.out.println("*****************");
		Supplier<String> su1 = () -> {
			String otp = "";
			for (int i = 1; i <= 6; i++) {
				otp = otp + (int) (Math.random() * 10);
			}
			return otp;
		};

		System.out.println(su1.get());

		System.out.println("*****************");
		System.out.println((int) (Math.random() * 10));
	}
}
