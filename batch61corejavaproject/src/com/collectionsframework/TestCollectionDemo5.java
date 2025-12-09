package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started!");

		Collection<String> fruits = new ArrayList<>();
		fruits.add("Orange");
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Grapes");
		fruits.add("Sapota");

		Object[] objs = fruits.toArray();
		for (Object obj : objs) {
			System.out.println(obj);
		}

		System.out.println("*****************");
		Collection<String> Veggies = new ArrayList<>();
		Veggies.add("Tomato");
		Veggies.add("Potato");
		Veggies.add("Bendis");
		Veggies.add("Banana");

		fruits.retainAll(Veggies);
		System.out.println(fruits);
		System.out.println(Veggies);

	}

}
