package com.multithreading;

class Test {

	void method1() {

	}

}

public class TestThDemo3 extends Test implements Runnable {

	@Override
	public void run() {
		System.out.println("run method called !");

		for (int i = 0; i < 10; i++) {
			System.out.println("run : " + i);
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started !!");

		TestThDemo3 r = new TestThDemo3();// Runnable Object
		Thread t1 = new Thread(r);
		t1.start();
		t1.start();

		for (int i = 0; i < 10; i++) {
			System.out.println("main : " + i);
		}

		System.out.println("main method ended !!");
	}

}
