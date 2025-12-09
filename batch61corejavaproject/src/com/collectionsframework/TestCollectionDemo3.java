package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {

		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(20);
		c.add(30);
		System.out.println(c.hashCode());

		Collection<Integer> c1 = new ArrayList<>();
		c1.add(10);
		c1.add(20);
		System.out.println(c1.hashCode());
		
		System.out.println(c.size());
		System.out.println(c1.size());

		if (!c.isEmpty()) {
			System.out.println("This collection has elements ");
		} else {
			c.add(800);
			c.add(900);
		}
		
		System.out.println(c);
		System.out.println(c1);

		System.out.println(c.equals(c1));

	}

}
