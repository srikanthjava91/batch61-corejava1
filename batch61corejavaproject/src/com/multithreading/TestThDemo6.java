package com.multithreading;

public class TestThDemo6 extends Thread {

	@Override
	public void run() {
		System.out.println("run method staretd ");
		Thread.yield();
		for (int i = 1; i <= 20; i++) {
			System.out.println("run ");
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestThDemo6 t4 = new TestThDemo6();
		t4.start();

		for (int i = 1; i <= 20; i++) {
			System.out.println("main ");
		}
	}

}
