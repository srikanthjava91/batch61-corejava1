package com.collectionsframework;

import java.util.SortedSet;
import java.util.TreeSet;

public class TestSetDemo2 {

	public static void main(String[] args) {

		SortedSet<Integer> ss = new TreeSet<>();
		ss.add(18);
		ss.add(42);
		ss.add(42);
		ss.add(48);
		ss.add(10);
		ss.add(16);
		ss.add(12);
		ss.add(13);
		ss.add(8);
//		ss.add("A");
//		ss.add("B");

		System.out.println(ss.first());
		System.out.println(ss.last());
//		Returns a view of the portion of this set 
//		whose elements are greater than or equal to fromElement. 
		System.out.println(ss.tailSet(16));
		System.out.println(ss.tailSet(21));

		System.out.println("*********************");
//		Returns a view of the portion of this set 
//		whose elements are strictly less than toElement.
		System.out.println(ss.headSet(16));
		System.out.println(ss.headSet(15));
		System.out.println(ss.subSet(10, 16));

		System.out.println(ss);
		System.out.println(ss.reversed());

	}

}
