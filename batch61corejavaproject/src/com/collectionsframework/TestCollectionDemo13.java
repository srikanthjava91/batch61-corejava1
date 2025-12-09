package com.collectionsframework;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class TestCollectionDemo13 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		List<Integer> al = new CopyOnWriteArrayList<>();
		al.add(100);
		al.add(200);
		al.add(300);
		al.add(400);
		al.add(500);

//		for (int i = 0; i <= al.size(); i++) {
//			System.out.println(al.get(i));
//			al.add(600);
//		}

//		for (Integer i1 : al) {
//			System.out.println(i1);
//			al.add(600);// java.util.ConcurrentModificationException
//		}
//		
//		System.out.println(al);

		Iterator<Integer> itr = al.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			al.add(600);// java.util.ConcurrentModificationException
		}
		
		System.out.println(al);
		
	}
}
