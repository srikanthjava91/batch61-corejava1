package com.java8features02;

//SAM : Single abstract method 
@FunctionalInterface
interface TestIn1 {
	void method1();
}

public class TestJ8Demo1 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestIn1 t1 = () -> System.out.println("Method1 called");
		t1.method1();
	}
}
