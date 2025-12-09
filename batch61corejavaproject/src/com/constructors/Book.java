package com.constructors;

public class Book {

	String name;
	String author;
	double price;

	// parameterized constructor with 2 params
	Book(String name, String author) {
		this(200.00);
		this.name = name;
		this.author = author;

	}

	// parameterized constructor with 2 params
	Book(double price) {
//		this("J2EE", "Apache");
		this.price = price;
	}

	// no arg constructor
	Book() {
		this("unknown", "unknown"); // constructor calling
		System.out.println("no arg constructor !");
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
//		Book b = new Book();
//		b.show();

//		Book b1 = new Book("Java", "James");
//		b1.show();
//		
		Book b2 = new Book(100.00);
		b2.show();

	}

	void show() {
		System.out.println(name);
		System.out.println(author);
		System.out.println(price);
		System.out.println("**********************");
	}

}
