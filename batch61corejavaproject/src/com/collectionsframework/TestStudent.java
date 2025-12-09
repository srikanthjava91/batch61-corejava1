package com.collectionsframework;

class Student extends Object {
	int sid;
	String sname;

	@Override
	public String toString() {
		return "Student Info - ID : " + sid + " Name : " + sname;
	}
}

public class TestStudent {
	public static void main(String[] args) {
		System.out.println("Hello main !");

		Student s1 = new Student();
		System.out.println(s1);
		System.out.println(s1.toString());// Address of the Object
	}
}
