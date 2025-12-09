package com.multithreading;

class AudioInfo extends Thread {
	@Override
	public void run() {
		System.out.println("Audio info called & name: " + Thread.currentThread().getName());
		for (int i = 1; i <= 10; i++) {
			System.out.println("Audio : " + i);
		}
	}
}

class VideoInfo extends Thread {
	@Override
	public void run() {
		System.out.println("Video info called & name: " + Thread.currentThread().getName());
		for (int i = 1; i <= 10; i++) {
			System.out.println("Video : " + i);
		}
	}
}

class TimerInfo extends Thread {
	@Override
	public void run() {
		System.out.println("Timer info called & name: " + Thread.currentThread().getName());
		for (int i = 1; i <= 10; i++) {
			System.out.println("Timer : " + i);
		}
	}
}

public class TestThVLCDemo3 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		AudioInfo ai = new AudioInfo();
		VideoInfo vi = new VideoInfo();
		TimerInfo ti = new TimerInfo();

		ai.start();
		vi.start();
		ti.start();

	}

}
