package com.innerclasses;

public class TestOuter2 {

	
	//Static Inner classes 
	static class TestInDemo2 {
		void display() {
			System.out.println("Hello display method called ");
		}
	}

	public static void main(String[] args) {
		System.out.println("main method from Outer class ");

		// 1st way
		TestInDemo2 t1 = new TestInDemo2();
		t1.display();

		// 2nd way
		TestOuter2.TestInDemo2 t2 = new TestOuter2.TestInDemo2();
		t2.display();

		new TestInDemo2().display();

	}

}
