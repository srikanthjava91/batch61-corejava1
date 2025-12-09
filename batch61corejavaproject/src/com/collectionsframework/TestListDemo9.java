package com.collectionsframework;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo9 {

	public static void main(String[] args) {

		List<Integer> al1 = new LinkedList<>();
		al1.add(10);
		al1.add(20);
		al1.add(30);
		al1.add(40);
		al1.add(50);

		System.out.println(al1);

//		Iterator<Integer> itr = al1.iterator();
//		while (itr.hasNext()) {
//			System.out.println(itr.next());
//		}

		System.out.println("********************");
		ListIterator<Integer> litr = al1.listIterator();

		while (litr.hasNext()) {
			System.out.println(litr.next());
		}
		System.out.println("********************");
		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
	}
}
