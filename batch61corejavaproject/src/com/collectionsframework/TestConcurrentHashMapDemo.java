package com.collectionsframework;

import java.util.*;
import java.util.concurrent.*;

public class TestConcurrentHashMapDemo {

	public static void main(String[] args) {

		Map<Integer, String> m1 = new ConcurrentHashMap<>();
		m1.put(1, "Rahul");
		m1.put(77, "Gill");
		m1.put(63, "Sky");
		m1.put(4, "Abhishek");

		System.out.println(m1);
		Set<Map.Entry<Integer, String>> entries = m1.entrySet();
		for (Map.Entry<Integer, String> entry : entries) {
			m1.put(72, "Tilak");
		}
		System.out.println(m1);
	}
}
