package com.multithreading;

class JThread1 extends Thread {
	int sum = 0;

	@Override
	public void run() {
		for (int i = 0; i <= 100; i++) {
			System.out.println("J Thread1 :" + i);
			sum = sum + i;
		}

		System.out.println("J1 Total Sum : " + sum);
	}
}

class JThread2 extends Thread {
	int sum = 0;
	JThread3 j3;

	public JThread2(JThread3 j3) {
		this.j3 = j3;
	}

	@Override
	public void run() {
		for (int i = 100; i <= 200; i++) {
			System.out.println("J Thread2 :" + i);
			sum = sum + i;

			if (i == 150) {
				try {
					j3.join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}

		System.out.println("J2 Total Sum : " + sum);
	}
}

class JThread3 extends Thread {
	int sum = 0;

	@Override
	public void run() {
		for (int i = 200; i <= 300; i++) {
			System.out.println("J Thread3 :" + i);
			sum = sum + i;
		}

		System.out.println("J3 Total Sum : " + sum);
	}
}

public class TestThDemo5 {

	public static void main(String[] args) {

		JThread1 j1 = new JThread1();

		JThread3 j3 = new JThread3();
		JThread2 j2 = new JThread2(j3);

		j1.start();
		j2.start();
		j3.start();

	}

}
