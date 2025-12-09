package com.collectionsframework;

import java.util.IdentityHashMap;
import java.util.Map;

public class TestIdentityHashMapDemo {

	public static void main(String[] args) {
		Map<String, String> hm = new IdentityHashMap<>();
		String s1 = "Java";
		String s2 = "Java";
		hm.put(s1, "Srikanth");
		hm.put(s2, "Vcube");
		System.out.println(hm);
		System.out.println("******************");
		Map<String, String> hm1 = new IdentityHashMap<>();
		String s3 = new String("sql");
		String s4 = new String("sql");
		hm1.put(s3, "Vishwanath");
		hm1.put(s4, "Vcube");
		System.out.println(hm1);

	}
}
