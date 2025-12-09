package com.multithreading;

public class TestThDemo2 extends Thread {

	void main() {

		System.out.println("main method started !");
		System.out.println("Thread name : ******" + Thread.currentThread().getName());
		long start = System.currentTimeMillis();

		TestThDemo2 t = new TestThDemo2();
//		t.start();
		t.start();
//		t.run();

		for (int i = 1; i <= 20; i++) {
			System.out.println("main : " + i);
		}

		System.out.println("main method ended !");
		long end = System.currentTimeMillis();
		System.out.println("Total time Taken  :" + (end - start));
	}

//	@Override
//	public void start() {
//		
//	}

	@Override
	public void run() {
		System.out.println("welcome method started !");
		System.out.println("Thread name *****: " + Thread.currentThread().getName());
		for (int i = 1; i <= 20; i++) {
			System.out.println("welcome : " + i);
		}
		System.out.println("welcome method ended !");
	}
}
