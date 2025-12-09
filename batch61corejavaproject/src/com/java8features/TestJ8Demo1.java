package com.java8features;

@FunctionalInterface
interface In1 {
	abstract void method1();

	default void method2() {
		System.out.println("Method2 from In1");
	}
}

public class TestJ8Demo1 {

	public static void main(String[] args) {
		System.out.println("main method started from TestJ8Demo1");

		In1 i1 = () -> {
			System.out.println("Method1 called from Test1");
		};
		i1.method1();

	}
}
