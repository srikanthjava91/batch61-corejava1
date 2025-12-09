package com.innerclasses;

//Inner class Basic Examples 
public class TestOuter {

	private String msg = "Hello from Outer";

	public static void main(String[] args) {
		System.out.println("Hello Outer class !!");

		// 1st way
//		TestOuter outer = new TestOuter();
//		TestOuter.TestInDemO t1 = outer.new TestInDemO();
//		t1.showMessage();

		// 2nd way of calling Inner classes info
//		TestOuter.TestInDemO t2 = new TestOuter().new TestInDemO();
//		t2.showMessage();

		// 3rd way of creating object
		new TestOuter().new TestInDemO().showMessage();

	}

	class TestInDemO {
		public static void main(String[] args) {
			System.out.println("Hello Test Inner class ");
		}

		void showMessage() {
			System.out.println("Show msg called from Inner class !!");
			System.out.println(msg); // Accessing private member of outer class
		}

	}
}
