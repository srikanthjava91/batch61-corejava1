package com.Exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

//UCE 01 
public class TestExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method strated !!");

		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("in try");

			System.out.println("Enter a number : ");
			int a = sc.nextInt();//6.7

			System.out.println("Enter b number : ");
			int b = sc.nextInt();
			System.out.println(a / b);

		} catch (ArithmeticException e) {
			System.err.println("in catch Ar");
			e.printStackTrace();
		} catch (InputMismatchException e) {
			System.err.println("in catch Inp");
			e.printStackTrace();
		}

		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");
		System.out.println("main method ended !!");

	}

}
