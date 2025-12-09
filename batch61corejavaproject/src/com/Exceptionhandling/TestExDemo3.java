package com.Exceptionhandling;

public class TestExDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		try {
			System.out.println("In try ");
			System.out.println(10.5/0);
			
		} catch (ArithmeticException e) {
			System.err.println("In catch");
		}
		
		System.out.println("main method ended ");

	}

}
