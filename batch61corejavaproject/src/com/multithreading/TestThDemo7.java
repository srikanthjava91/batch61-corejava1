package com.multithreading;

public class TestThDemo7 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestThDemo7 t = new TestThDemo7();
		t.start();
		Thread.currentThread().setPriority(MIN_PRIORITY);
		System.out.println(Thread.currentThread());// Thread[#3,main,5,main]
		System.out.println(Thread.currentThread().getPriority());
		for (int i = 0; i < 50; i++) {
			System.out.println("main" + i);
		}
	}

	@Override
	public void run() {
		System.out.println("run method ");
		System.out.println(Thread.currentThread());// Thread[#26,Thread-0,5,main]
		for (int i = 0; i < 50; i++) {
			System.out.println("run" + i);
		}
	}
}
