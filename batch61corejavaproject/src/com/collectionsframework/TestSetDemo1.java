package com.collectionsframework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class TestSetDemo1 {
	// 32 18 72 10 44 45
	public static void main(String[] args) {

		Set<String> s1 = new LinkedHashSet<>();
		s1.add(null);
		s1.add(null);
		s1.add("Dhoni");
		s1.add("Kohli");
		s1.add("Rohit");
		s1.add("Rahul");
		s1.add("Jadeja");
		s1.add("Dhoni");
		s1.add("Kohli");
		s1.add("Rohit");
		System.out.println(s1);

//		Constructs a new, empty set; 
//		the backing HashMap instance has default initial capacity (16) and load factor (0.75).
		Set<Integer> s = new HashSet<>();
		s.add(null);// 10
		s.add(10);// 10
		s.add(18);// 2
		s.add(null);
		s.add(34);// 2
		s.add(45);// 13
		s.add(44);// 12
		s.add(72);// 8
		s.add(32);// 0
		s.add(44);// 12
		s.add(72);// 8
		s.add(32);// 0
		System.out.println(s);
	}
}
