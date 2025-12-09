package com.java8features02;

@FunctionalInterface
interface TestIn5 {
	int multiplication(int n);

	default void method2() {
		System.out.println("methdo2 called !");
	}
	
	default void method3() {
		System.out.println("methdo3 called !");
	}
	
	static void method4() {
		System.out.println("method4 called ");
	}
}

public class TestJ8Demo5 {

	public static void main(String[] args) {

		TestIn5 i5 = (n) -> n * n;
		System.out.println(i5.multiplication(10));
		i5.method2();
		i5.method3();
		TestIn5.method4();
		
	}
}
