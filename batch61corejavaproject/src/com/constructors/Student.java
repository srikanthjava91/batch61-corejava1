package com.constructors;

public class Student {

	int sid;
	String sname;
	int age;
	long phone;

	// your class name + method name is same then we can consider as Constructor
	// no arg constructor
	Student() {
		System.out.println("no arg constructor called ");
	}

//	the below one is not a constructor 
//	student(){
//	
//	}

	// Parameterized constructor
	Student(int id, String nm, int a, long p) {
		System.out.println("Parameterized constructor called !");
		sid = id;
		sname = nm;
		age = a;
		phone = p;
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		// Below Object is created with the help of default constructor.
		// Below Object is create with the help of no arg constructor
		Student s1 = new Student();
		s1.sid = 123;
		s1.sname = "Ram";
		s1.age = 21;
		s1.phone = 9999999999L;
		s1.show();

		Student s2 = new Student(345, "Sri", 21, 9898989898L);
		s2.show();

		Student s3 = new Student(666, "Vishwa", 22, 9897979898L);
		s3.show();

	}

	void show() {

		System.out.println("Student ID : " + sid);
		System.out.println("Student Name : " + sname);
		System.out.println("Student Age  :" + age);
		System.out.println("Student Phone : " + phone);
		System.out.println("******************************");
	}
}
