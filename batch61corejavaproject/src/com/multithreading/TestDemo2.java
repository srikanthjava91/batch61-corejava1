package com.multithreading;

public class TestDemo2 implements Runnable {

	void main(String[] args) {
		System.out.println("Hello main ");

		TestDemo2 r = new TestDemo2();
		Thread t = new Thread(r);
		t.start();
	
		Thread.currentThread().setName("My main ");
		System.out.println("main thread Name : " + Thread.currentThread().getName());
		for (int i = 0; i <= 10; i++) {
			System.out.println("main ");
		}
	}

	@Override
	public void run() {

		Thread.currentThread().setName("hello");
		System.out.println("run thread Name : " + Thread.currentThread().getName());
		for (int i = 0; i <= 5; i++) {
			System.out.println("run ");
		}

	}

}
