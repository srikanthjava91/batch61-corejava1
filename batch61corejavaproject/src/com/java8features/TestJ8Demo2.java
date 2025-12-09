package com.java8features;

@FunctionalInterface
interface In2 {
	void addition();
}

public class TestJ8Demo2 {

	public static void main(String[] args) {

		In2 i2 = () -> System.out.println("method2 called from test2");
		i2.addition();
	}
}
