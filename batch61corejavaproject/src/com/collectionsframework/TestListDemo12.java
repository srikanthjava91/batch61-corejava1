package com.collectionsframework;

import java.util.Stack;

//Stack : LIFO : Last In First Out
public class TestListDemo12 {

	public static void main(String[] args) {

		Stack<String> books = new Stack<>();

		books.push("J2SE");
		books.push("J2EE");
		books.push("Spring");
		books.push("SpringBoot");
		books.push("Web Technologies");
		books.push("SQL");
		books.push("Microservices");

		// Removes the object at the top of this stack and returns that object as the
		// value of this function.
		// EmptyStackException - if this stack is empty.
		System.out.println(books.pop());// Micro-services
		// Looks at the object at the top of this stack without removing it from the
		// stack
		System.out.println(books.peek());// SQL

		System.out.println(books.search("SpringBoot"));
		System.out.println(books);

	}

}
