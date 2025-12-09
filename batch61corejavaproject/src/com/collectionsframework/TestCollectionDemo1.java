package com.collectionsframework;

import java.util.Collection;
import java.util.ArrayList;

public class TestCollectionDemo1 {

	public static void main(String[] args) {

//		Collection is a raw type. 
//		References to generic type Collection<E> should be parameterized
		Collection<Integer> c = new ArrayList<>(10);
		c.add(200);
		c.add(300);
		c.add(100);
		c.add(100);
		c.add(null);
		c.add(null);
		System.out.println(c);

	}

}
