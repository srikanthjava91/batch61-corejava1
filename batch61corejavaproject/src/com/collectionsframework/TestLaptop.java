package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {

		Laptop l3 = new Laptop("HP", "Pavilion I5", 70000.00, 8);
		Laptop l4 = new Laptop("Mac", "Pro Book ", 160000.00, 4);
		Laptop l1 = new Laptop("Dell", "Intel Core I7", 120000.00, 32);
		Laptop l2 = new Laptop("Lenevo", "ThinkPad I5", 90000.00, 16);

		List<Laptop> ll = new ArrayList<Laptop>();

		ll.add(l3);
		ll.add(l4);
		ll.add(l1);
		ll.add(l2);

//		Comparator<Laptop> c = new Comparator<Laptop>() {
//			@Override
//			public int compare(Laptop o1, Laptop o2) {
//				if (o1.price < o2.price) {
//					return -1;
//				} else if (o1.price > o2.price) {
//					return 1;
//				} else {
//					return 0;
//				}
//			}
//		};

		Comparator<Laptop> c = (o1, o2) -> (o1.price < o2.price) ? 1 : (o1.price > o2.price) ? -1 : 0;
		Collections.sort(ll, c);
		for (Laptop l : ll) {
			System.out.println(l);
		}

	}

}
