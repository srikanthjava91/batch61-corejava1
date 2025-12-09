package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestListDemo7 {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<>();
		
		l.add(10);
		l.add(15);
		l.add(17);
		l.add(18); //// 10 15 17 18 
		
		l.add(1, 16);// 10 16 15 17 18
		l.add(2, 19);// 10 16 19 15 17 18
		l.add(0, 21);// 21 10 16 19 15 17 18
		l.add(1, 14);// 21 14 10 16 19 15 17 18

		// Replaces the element at the specified position in this list with the
		// specified element (optional operation).
		l.set(7, 500);

		System.out.println(l.get(6));//17
		System.out.println(l);//// 21 14 10 16 19 15 17 500

		System.out.println("using for loop ***********");
		for (int i = 0; i < l.size(); i++) {
			System.out.print(l.get(i) + " ");
		}

		System.out.println();
		System.out.println("using for each loop or enhanced for loop ***********");
		for (Integer i : l) {
			System.out.print(i + " ");
		}

		System.out.println();
		System.out.println("using Iterators ******************");
		Iterator<Integer> itr = l.iterator();
		while (itr.hasNext()) {
			System.out.print(itr.next() + " ");
		}
	}
}
