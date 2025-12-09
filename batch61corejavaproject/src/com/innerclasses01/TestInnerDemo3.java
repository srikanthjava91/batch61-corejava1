package com.innerclasses01;

public class TestInnerDemo3 {
	private String msg = "Hello from Outer";

	class Inner {
		void showMessage() {
			System.out.println(msg); // Accessing private member of outer class
		}
	}

	public static void main(String[] args) {
		TestInnerDemo3 outer = new TestInnerDemo3();
		TestInnerDemo3.Inner inner = new TestInnerDemo3().new Inner(); // Need outer object to create inner
		inner.showMessage();
	}
}
