package com.collectionsframework;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

public class TestListDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		Vector<Integer> v = new Vector<>();
		v.addElement(600);
		v.addElement(700);
		v.addElement(400);
		v.addElement(300);
		v.addElement(400);
		v.addElement(300);
		v.addElement(null);
		v.addElement(null);
		v.addElement(300);
		v.addElement(400);
		v.addElement(300);
		v.addElement(null);
		v.addElement(null);

		Enumeration<Integer> en = v.elements();
		while (en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}

		Iterator<Integer> itr = v.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println(v);

	}

}
