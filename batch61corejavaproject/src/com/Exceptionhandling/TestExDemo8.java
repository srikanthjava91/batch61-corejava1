package com.Exceptionhandling;

public class TestExDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		try {
			System.out.println("in try1 ");
//			System.out.println(10/0);

			try {
				System.out.println("in try2");
				System.out.println(10/0);
			} catch (Exception e1) {
				System.out.println("in catch of E2");
				try {
					
				}finally {
					
				}
			}finally {
				
			}

		} catch (Exception e) {
			System.err.println("in catch1");
			try {
				System.out.println("in try3");
			} catch (Exception e3) {
				System.out.println("in catch of E3");
			}

		} finally {
			System.out.println("in finally1 ");
			try {
				System.out.println("in try4");
				System.out.println(10/0);
			} catch (Exception e4) {
				System.out.println("in catch of E4");
			}
		}

		System.out.println("main method ended ");
	}
}
