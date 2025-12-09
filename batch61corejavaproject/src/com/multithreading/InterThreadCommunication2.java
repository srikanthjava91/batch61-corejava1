package com.multithreading;

class Queue1 {

	int i;
	boolean status = false;

	synchronized void put(int i) throws InterruptedException {
		while (status) {
			wait();
		}
		this.i = i;
		System.out.println("PUT : " + i);
		status = true;
		notify();
	}

	synchronized void get() throws InterruptedException {

		while (!status) {
			wait();
		}
		System.out.println("GET : " + i);
		status = false;
		notify();

	}

}

class Producer1 implements Runnable {

	Queue1 q1;

	public Producer1(Queue1 q1) {
		this.q1 = q1;

		Thread t = new Thread(this, "Producer1");
		t.start();
	}

	@Override
	public void run() {

		int i = 0;

		while (true) {

			try {
				q1.put(i++);
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}

class Consumer1 implements Runnable {

	Queue1 q1;

	public Consumer1(Queue1 q1) {
		this.q1 = q1;
		Thread t = new Thread(this, "Consumer1");
		t.start();
	}

	@Override
	public void run() {

		while (true) {

			try {
				q1.get();
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class InterThreadCommunication2 {

	public static void main(String[] args) {
		System.out.println("main method strated !");
		Queue1 q1 = new Queue1();

		Producer1 p1 = new Producer1(q1);
		Consumer1 c1 = new Consumer1(q1);

	}

}
