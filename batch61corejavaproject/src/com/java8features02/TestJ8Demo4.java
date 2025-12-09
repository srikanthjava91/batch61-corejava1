package com.java8features02;

@FunctionalInterface
interface TestIn4 {
	String hello(String a, String b);
}

public class TestJ8Demo4 {

	public static void main(String[] args) {
		TestIn4 t4 = (s1, s2) -> s1.concat(s2);
		System.out.println(t4.hello("javais", "simple"));
	}
}
