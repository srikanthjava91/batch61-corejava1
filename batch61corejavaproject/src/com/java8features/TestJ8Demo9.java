package com.java8features;

import java.util.Arrays;
import java.util.List;

public class TestJ8Demo9 {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(2, 3, 5, 6, 7,8, 9, 10);
		int sum = numbers.stream()
						.filter(n -> n % 2 == 0)//2 6 8 10 
						.map(n -> n * n)		//4 36 64 100
						.reduce(0, Integer::sum);
		System.out.println(sum);

	}

}
