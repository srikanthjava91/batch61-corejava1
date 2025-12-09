package com.java8features;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestJ8Demo6 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		List<String> names = new ArrayList<>();

		names.add("Kohli");
		names.add("Gaikwad");
		names.add("Rohit");
		names.add("K L rahul");
		names.add("Harshith Rana");
		names.add("Gambir");
		names.add("Jadeja");
		
		List<String> updatedNames1 = names.stream()
										  .map(s->s=s.concat(" -India"))
										  .sorted()
										  .collect(Collectors.toList());
		System.out.println(updatedNames1);
		System.out.println("******************************");
		List<String> updatedNames=names.stream()
									   .filter(s->s.contains("h"))
									   .sorted()
									   .collect(Collectors.toList());
		System.out.println("******************************");
//		Stream<String> st = names.stream();
//		List<String> updatedNames = st.filter(s -> s.contains("h")).collect(Collectors.toList());
		
		System.out.println(updatedNames);

	}
}
