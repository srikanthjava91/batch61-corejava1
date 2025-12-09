package com.java8features02;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

//WAP to print all Students info including marks and also Grade.

class Student {
	String name;
	int marks;

	public Student(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}
}

public class TestJ8Demo13 {

	public static void main(String[] args) {

		Function<Student, String> f1 = (student) -> {
			String grade = "";
			int marks = student.marks;

			if (marks >= 80)
				grade = "A";
			else if (marks >= 60)
				grade = "B";
			else if (marks >= 50)
				grade = "C";
			else if (marks >= 35)
				grade = "D";
			else
				grade = "Failed";

			return grade;
		};

		Student[] students = { new Student("Sai charan", 95), new Student("Mahesh", 85), new Student("Chandu", 75),
				new Student("Prabhu", 65) };

		Predicate<Integer> p1 = (i) -> i > 80;
		Consumer<Student> c1 = (st) -> {
			System.out.println("Name : " + st.name);
			System.out.println("Marks : " + st.marks);
			System.out.println("Grade : " + f1.apply(st));
		};

		for (Student student : students) {
			System.out.println("***************");
			if (p1.test(student.marks)) {
				c1.accept(student);
			}
		}
	}
}
