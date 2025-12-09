package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class TestMapDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		Map<Character, Integer> map = new HashMap<>();

		// reading the elements from a String
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String str = sc.nextLine();

		// Converting String to Array of characters
		char[] ch = str.toCharArray();// app

		for (char c : ch) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);//
			} else {
				map.put(c, 1);// a=1,p=2,
			}
		}

		Set<Entry<Character, Integer>> entries = map.entrySet();

		for (Entry<Character, Integer> e : entries) {
			System.out.println(e.getKey() + "-> " + e.getValue());
		}

//		System.out.println(map);
	}
}
