package com.collectionsframework;

import java.util.Hashtable;
import java.util.Map;

public class TestMapDemo3 {

	public static void main(String[] args) {

		Map<Integer, String> m1 = new Hashtable<Integer, String>();
		m1.put(18, "Kohli");// 2
		m1.put(7, "MSD");// 7
		m1.put(45, "Rohit");// 13
		m1.put(1, "KL rahul");// 1
		m1.put(8, "Jadeja");// 8
		m1.put(78, "Gill");// 14
		m1.put(3, "Mahesh");// 3
		m1.put(4, "Varun");// 4
		m1.put(5, "Shiva");// 5
		m1.put(6, "Sandeep");// 6
		m1.put(7, "Sri");// 7
		m1.put(8, "Srinivas");// 8
		m1.put(9, "Aditya");// 9
		m1.put(10, "Sachin");// 10
		m1.put(48, "Sachin");// 0
		m1.put(null, "Aditya");
		m1.put(null, "Srikanth");

		System.out.println(m1);

	}

}
