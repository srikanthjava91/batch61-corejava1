package com.Exceptionhandling;

public class TestExDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		try {
			System.out.println("in try ");
//			String s = null;
//			System.out.println(s.length());

			String s1 = "Srikanth";//0 1 2 3 4 5 6 7 
			System.out.println(s1.charAt(10));
			System.out.println("Hello");
		} catch (StringIndexOutOfBoundsException e) {
			System.err.println("in catch ");
			System.err.println(e.getMessage());
			System.err.println(e.toString());
		}

		System.out.println("main method ended !");
	}
}
