package com.java8features02;

import java.util.function.Function;

public class TestJ8Demo14 {

	public static void main(String[] args) {

		Function<Integer, Integer> f1 = i -> 4 * i;
		Function<Integer, Integer> f2 = i -> i * i;

		Function<Integer, Integer> f3 = f1.andThen(f2);
		System.out.println(f3.apply(2));// 64

		Function<Integer, Integer> f4 = f1.compose(f2);
		System.out.println(f4.apply(2));//16
	}

}
