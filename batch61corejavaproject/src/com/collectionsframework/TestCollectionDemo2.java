package com.collectionsframework;

import java.util.Collection;
import java.util.ArrayList;

public class TestCollectionDemo2 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();
		boys.add("Varun");
		boys.add("Charan");
		boys.add("Vinay");
		boys.add("Arun");
		boys.add("Suman");
		boys.add("Sudheer");

		Collection<String> girls = new ArrayList<>();
		girls.add("Rashmika");
		girls.add("Bhagya Sri");
		girls.add("Samantha");
		girls.add("Anushka");
		girls.add("Deepika");

		Collection<String> students = new ArrayList<>();
		students.addAll(boys);
		students.addAll(girls);

//		boys.clear();
//		students.clear();

		System.out.println(students);
		System.out.println(boys);// []
		boys.add("Teja");
		System.out.println(boys.contains("Arun"));// true

//		Returns true if this collection contains all of the elements 
//		in the specified collection
		System.out.println(students.containsAll(boys));//

//		for (String student : students) {
//			System.out.println(student);
//		}
	}

}
