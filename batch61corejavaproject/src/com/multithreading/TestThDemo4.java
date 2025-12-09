package com.multithreading;

public class TestThDemo4 extends Thread {

	@Override
	public void run() {
		System.out.println("run method staretd ");
		for (int i = 1; i <= 10; i++) {
			System.out.println("run ");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.err.println("catch of IE !!" + e.getMessage());
			}
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestThDemo4 t4 = new TestThDemo4();
		t4.start();
		t4.interrupt();
		

		for (int i = 1; i <= 10; i++) {
			System.out.println("main ");
//			Thread.sleep(1000);
		}
	}

}
