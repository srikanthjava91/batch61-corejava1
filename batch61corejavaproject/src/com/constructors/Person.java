package com.constructors;

//Parent or Super or Base 
public class Person {
	int id;
	String name;
	int age;

	public Person() {
		this(1, "Shiva", 21);
		System.out.println("No arg constructor from Person ");
	}

	public Person(int id, String name, int age) {
		this.id = id;
		this.name = name;
		this.age = age;
	}

	public static void main(String[] args) {
		System.out.println("main method started from Person");
	}

}

//Child or sub or Derived 
class Student1 extends Person {
	int id;
	String name;
	int age;

	public Student1() {
		this(3, "Aditya", 21);
//		super(2, "Prasad", 22);

	}

	public Student1(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}

	public static void main(String[] args) {
		System.out.println("main method stratd from Student1");

		Student1 s1 = new Student1();
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.age);
	}
}
