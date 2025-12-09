package com.accessmodifiers01;

public class TestAccessDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started from TestAcessDemo2");

		TestAccessDemo1 t1 = new TestAccessDemo1();
		System.out.println("********");
		// Accessing default data members outside of the class+ within the package
		System.out.println(t1.a2);
		System.out.println(t1.name2);
		t1.method2();

		System.out.println("********");
		// Accessing public data members within the package
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		System.out.println("********");
		// Accessing protected data members within the package
		System.out.println(t1.a4);
		System.out.println(t1.name4);
		t1.method4();

		// The constructor TestAccessDemo1() is not visible
//		TestAccessDemo1 t1 = new TestAccessDemo1();

//		Accessing the data from one class to another class is not possible if the data members are private.
//		CE: The field TestAccessDemo1.a1 is not visible
//		CE: The field TestAccessDemo1.name1 is not visible
//		CE: The method method1() from the type TestAccessDemo1 is not visible
//		System.out.println(t1.a1);
//		System.out.println(t1.name1);
//		t1.method1();

	}
}
