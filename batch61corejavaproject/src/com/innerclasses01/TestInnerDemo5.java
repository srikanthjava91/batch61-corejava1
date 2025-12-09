package com.innerclasses01;

public class TestInnerDemo5 {
	void outerMethod() {
		int num = 100; // Effectively final in Java 8+

		class LocalInner {
			void print() {
				System.out.println("Value: " + num);
			}
		}

		LocalInner local = new LocalInner();
		local.print();
	}

	public static void main(String[] args) {
		new TestInnerDemo5().outerMethod();
	}
}
