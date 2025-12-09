package com.multithreading;

public class t {

	public static void main(String[] args) {

		final Object resource1 = "Laptop";
		final Object resource2 = "Charger";

		Thread t1 = new Thread(() -> {
			synchronized (resource1) {
				System.out.println("Thread 1: Locked Laptop");

				try {
					Thread.sleep(1000);
				} catch (Exception e) {
				}

//				System.out.println("Thread 1: Waiting for Charger");
				synchronized (resource2) {
					System.out.println("Thread 1: Locked Charger");
				}
			}
		});

		Thread t2 = new Thread(() -> {
			synchronized (resource2) {
				System.out.println("Thread 2: Locked Laptop");

				try {
					Thread.sleep(1000);
				} catch (Exception e) {
				}

//				System.out.println("Thread 2: Waiting for Laptop");
				synchronized (resource1) {
					System.out.println("Thread 2: Locked Charger");
				}
			}
		});

		t1.start();
		t2.start();
	}
}
