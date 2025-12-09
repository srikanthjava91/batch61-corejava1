package com.Exceptionhandling;

public class TestExDemo9 {

	static void hello() {
		System.out.println("Hello");

		try {

		} catch (Exception e) {

		} finally {

		}

		return;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		hello();
		try {
			System.out.println("In try ");
			return;

//			System.out.println("hello123");
		} catch (Exception e) {
			System.err.println("in catch");
			System.exit(0);
		} finally {
			System.out.println("in finally ");
		}

		System.out.println("main method ended");
	}

}
