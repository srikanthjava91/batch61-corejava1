package com.innerclasses01;

public class TestInnerDemo4 {
	private static String msg = "Hello from Static Nested Class";

	static class Nested {
		void display() {
			System.out.println(msg); // Only static members of outer class are accessible
		}
	}

	public static void main(String[] args) {
		TestInnerDemo4.Nested nested = new TestInnerDemo4.Nested(); // No outer object needed
		nested.display();
	}
}
