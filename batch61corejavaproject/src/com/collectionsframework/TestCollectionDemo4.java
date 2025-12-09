package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo4 {

	public static void main(String[] args) {

		Collection<String> t20 = new ArrayList<>();

		t20.add("Abhishek");
		t20.add("SKY");
		t20.add("Gill");
		t20.add("Tilak");
		t20.add("Dube");
		t20.add("Bhumra");
		t20.add("Sanju");

		Collection<String> test = new ArrayList<>();
		test.add("KL Rahul");
		test.add("Yasashvi");
		test.add("Jadeja");

		Collection<String> cricketers = new ArrayList<>();
		cricketers.addAll(t20);
		cricketers.addAll(test);

		cricketers.removeAll(test);
		System.out.println(cricketers);

		System.out.println("****************");
		t20.remove("Tilak");
		System.out.println(t20);

		// for each loop
		for (String name : t20) {
			System.out.println(name);
		}

		System.out.println("****************");
		Iterator<String> itr = t20.iterator();
		while (itr.hasNext()) {
			if (itr.next().equals("Gill")) {
				itr.remove();
			}
		}
		System.out.println(t20);

	}

}
