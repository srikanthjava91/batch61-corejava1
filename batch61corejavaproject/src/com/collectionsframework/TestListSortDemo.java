package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestListSortDemo {

	public static void main(String[] args) {

		List<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(7);
		al.add(18);
		al.add(45);
		al.add(1);
		al.add(8);
		Collections.sort(al);
		System.out.println(al);

		List<String> ll = new ArrayList<>();
		ll.add("Siraj");
		ll.add("Gill");
		ll.add("Harshit Rana");
		ll.add("Gautham");
		ll.add("Abhishek");
		Collections.sort(ll);
		System.out.println(ll);

	}

}
