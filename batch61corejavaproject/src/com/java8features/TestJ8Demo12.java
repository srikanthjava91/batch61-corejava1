package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestJ8Demo12 {

	public static void main(String[] args) {

		List<String> list = Arrays.asList("Java", "Python","vcube","Srikanth");
		List<Integer> lengths = list.stream()
									.map(s -> s.length()) // Converts String → Integer
									.collect(Collectors.toList());

		System.out.println(lengths);
		
		List<List<String>> list1 = Arrays.asList(
                Arrays.asList("Java", "Spring"),
                Arrays.asList("Python", "Django"),
                Arrays.asList("Vcube", "Java")
        );
		
		List<String> result = list1.stream()
                				  .flatMap(s -> s.stream()) // flatten
                				  .collect(Collectors.toList());
		
		System.out.println(result);
		

	}

}
