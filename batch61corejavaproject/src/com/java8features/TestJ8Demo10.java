package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class TestJ8Demo10 {

	public static void main(String[] args) {

		long count = Stream.of("apple", "banana", "cherry")
						   .filter(s -> s.contains("a"))
						   .count();
		System.out.println(count); // Output: 2

		List<Double> salaries = Arrays.asList(800000.00, 500000.00, 600000.00, 400000.00, 1000000.00, 1200000.00,
				600000.00, 800000.00, 900000.00);

		salaries.stream().filter(d -> d <= 800000.00).map(i -> i + 50000.00)
//				.forEach(c->System.out.println(c));
				.forEach(System.out::println);

	}

}
