package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestJ8Demo8 {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("VenkataNagaSrikanth", "Vishwanath", "Vcube","Vcube", "Java", "JNTU");
		List<String> updatedNames= names.stream()
									    .filter(s->s.startsWith("V"))
									    .map(a->a.toUpperCase())
									    .sorted()
									    .distinct()
									    .limit(2)
									    .collect(Collectors.toList());
		
		System.out.println(updatedNames);
		

	}

}
