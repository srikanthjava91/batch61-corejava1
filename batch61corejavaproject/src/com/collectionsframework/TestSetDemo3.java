package com.collectionsframework;

import java.util.NavigableSet;
import java.util.TreeSet;

public class TestSetDemo3 {

//	/A SortedSet extended with navigation methods reporting closest matches 
//	for given search targets. 
	public static void main(String[] args) {
		NavigableSet<Integer> ss = new TreeSet<>();

		ss.add(30);
		ss.add(20);
		ss.add(50);
		ss.add(100);
		ss.add(200);
		ss.add(150);
		ss.add(300);
		ss.add(250);
		ss.add(800);
		ss.add(900);
		ss.add(1000);
		ss.add(600);
		ss.add(500);

//		Returns the greatest element in this set less than or equal to 
//		the given element, or null if there is no such element.
		System.out.println(ss.floor(80));

//		Returns the least element in this set greater than or equal to 
//		the given element, or null if there is no such element.
		System.out.println(ss.ceiling(700));

		// Returns the least element in this set strictly greater than
//		the given element, or null if there is no such element.
		System.out.println(ss.higher(700));// 800

		// Returns the greatest element in this set strictly less than
//		the given element, or null if there is no such element.
		System.out.println(ss.lower(700));//600
		
		System.out.println(ss.ceiling(2000));
		System.out.println(ss.floor(5));

		System.out.println(ss);
	}

}
