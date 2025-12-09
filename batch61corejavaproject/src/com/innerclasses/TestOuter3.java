package com.innerclasses;

//Inner class Inside methods 
public class TestOuter3 {

	public static void main(String[] args) {
		System.out.println("main method started from Outer ");

		TestOuter3 t1 = new TestOuter3();
		t1.hello();

	}

	void hello() {
		System.out.println("Hello method called ");
		int num = 100;

		class TestInDemo3 {
			void print() {
				System.out.println("Value: " + num);
			}

		}

		TestInDemo3 t3 = new TestInDemo3();
		t3.print();
	}

}
