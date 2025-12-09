package com.stringhandling;

public class TestStrDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		TestStrDemo4 t = new TestStrDemo4();
		System.out.println(t);// Address of the Object
		String s = new String();
		System.out.println(s);// null or emptySpace or address

		System.out.println("Address : " + System.identityHashCode(s));
		System.out.println("main method ended ");

	}

}
