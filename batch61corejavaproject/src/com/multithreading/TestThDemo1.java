package com.multithreading;

public class TestThDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		TestThDemo1 t1 = new TestThDemo1();
		t1.start();

		for (int i = 0; i < 100; i++) {
			System.out.println("main ");
		}
		System.out.println("Current Thread info : " + Thread.currentThread());

	}

	@Override
	public void run() {

		for (int i = 0; i < 100; i++) {
			System.out.println("Hello ");
		}

		System.out.println("Current Thread info : " + Thread.currentThread());
	}
}
