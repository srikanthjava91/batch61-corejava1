package com.stringhandling;

//var args 
public class TestStrDemo16 {

	public static void main(String ...args) {
		System.out.println("main method strated !!");
		TestStrDemo16 t = new TestStrDemo16();
		t.addition("");
		t.addition("", 10);
		t.addition("", 10, 20);
		t.addition("", 10, 20, 30);
		t.addition("", 10, 20, 30, 40);
		t.addition("", 10, 20, 30, 40, 50);
		t.addition("", 10, 20, 30, 40, 50, 60);
		t.addition("", 10, 20, 30, 40, 50, 60, 70, 80, 90);

	}

	// The variable argument type int of the method addition must be the last
	// parameter
	void addition(String s, int... a) {
		int sum = 0;

		for (int number : a) {
			sum = sum + number;
		}

		System.out.println("sum of the numbers : " + sum);
	}

}
