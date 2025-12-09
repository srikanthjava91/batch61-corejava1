package com.java8features02;

@FunctionalInterface
interface TestIn2 {
	void method1(int a);
}

public class TestJ8Demo2 {

	public static void main(String[] args) {

//		TestIn2 t2 = (int a) -> {
//			System.out.println(a * a * a);
//		};

//		TestIn2 t2 = (a) -> {
//			System.out.println(a * a * a);
//		};

		TestIn2 t2 = a -> System.out.println(a * a * a);
		t2.method1(10);// 1000
		t2.method1(9);// 729
	}
}
