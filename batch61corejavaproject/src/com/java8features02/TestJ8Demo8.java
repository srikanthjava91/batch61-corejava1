package com.java8features02;

public class TestJ8Demo8 {

	public static void main(String[] args) {
		Thread m1 = new Thread() {
			public void run() {
				for (int i = 0; i < 10; i++) {
					System.out.println("run method called " + i);
				}
			}
		};

		m1.start();
		m1.getPriority();

		for (int i = 0; i < 10; i++) {
			System.out.println("main method called " + i);
		}
	}
}
