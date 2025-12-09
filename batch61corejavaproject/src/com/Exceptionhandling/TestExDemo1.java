package com.Exceptionhandling;

public class TestExDemo1 {

	{
		System.out.println("Hello instance !");
//		TestExDemo1 t1 = new TestExDemo1();
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestExDemo1 t1 = new TestExDemo1();
		t1.show();

	}

	void show() {
		System.out.println("show method called !");
	}

}
