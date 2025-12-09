package com.collectionsframework;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class TestListDemo8 {

	public static void main(String[] args) {

		List<Integer> numbers = new LinkedList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		System.out.println(numbers.remove(numbers.indexOf(100)));
		System.out.println(numbers);// 20 30 40 50 60

		List<Integer> numbers1 = numbers.subList(1, 4);
		System.out.println(numbers1);

		List<String> t20 = new ArrayList<>();
		t20.add("Gill");
		t20.add("Abhishek");
		t20.add("Sanju");

		List<String> odi = new ArrayList<>();
		odi.add("Gill");
		odi.add("Virat");
		odi.add("Rohit");

		List<String> test = new ArrayList<>();
		test.add("Gill");
		test.add("siraj");
		test.add("Jaddu");

		List<String> crickTeam = new ArrayList<>();
		System.out.println(crickTeam.size());
		crickTeam.addAll(t20);
		crickTeam.addAll(0, odi);
		crickTeam.addAll(1, test);

		System.out.println(crickTeam);
		System.out.println(crickTeam.remove("Jaddu"));
		System.out.println(crickTeam);
	}
}
