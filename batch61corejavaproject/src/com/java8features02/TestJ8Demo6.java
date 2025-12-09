package com.java8features02;

public class TestJ8Demo6 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Runnable r = () -> {
			System.out.println("run method called ");
			for (int i = 0; i < 20; i++) {
				System.out.println("run :" + i);
			}
		};
		
		Runnable r1 = () -> {
			System.out.println("run1 method called ");
			for (int i = 0; i < 20; i++) {
				System.out.println("run1 :" + i);
			}
		};

		Thread t1 = new Thread(r);
		t1.start();
		
		Thread t2 = new Thread(r1);
		t2.start();

		for (int i = 1; i <= 20; i++) {
			System.out.println("main  : " + i);
		}
	}

}
