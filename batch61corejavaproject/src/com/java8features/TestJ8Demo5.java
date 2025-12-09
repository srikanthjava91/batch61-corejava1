package com.java8features;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestJ8Demo5 {

	public static void main(String[] args) {
		
		List<Integer> li = new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(5);
		li.add(4);
		li.add(2);
		li.add(21);
		li.add(12);
		li.add(25);
		
//		Stream<Integer> s1 = li.stream();
		List<Integer> li1 = li.stream()
							  .filter(i->i%2==0)
							  .sorted()
							  .collect(Collectors.toList());
		
		List<Integer> li2 = li.stream()
							  .map(i1->i1+10)
							  .sorted()
							  .collect(Collectors.toList());

		System.out.println(li1);
		System.out.println(li2);
		
	}

}
