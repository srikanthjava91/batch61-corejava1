package com.collectionsframework;

import java.util.Map;
import java.util.WeakHashMap;

class Temp {

	@Override
	public String toString() {
		return "temp";
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called !");
	}
}

public class TestWeakHashMapDemo {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started !");
		
		Map<Object, String> m1 = new WeakHashMap<>();
		Temp t1 = new Temp();
		m1.put(t1, "Srikanth");
		System.out.println(m1);
		
		
		t1 = null;
		System.gc();
		Thread.sleep(5000);
		System.out.println(m1);
		System.out.println("main method ended !");

	}

}
