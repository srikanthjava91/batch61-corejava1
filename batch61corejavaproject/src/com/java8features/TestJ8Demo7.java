package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestJ8Demo7 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		List<Integer> updatedlist = list.stream()
										.filter(i -> i % 2 == 0)
										.sorted()
										.collect(Collectors.toList());

		for(int i:updatedlist) {
			System.out.print(i +" ");
		}
	}

}
