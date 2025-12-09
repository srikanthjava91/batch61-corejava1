package com.stringhandling;

import java.util.Scanner;

//equals vs equalsIgnorecase is the best example for login applications 
//user_name should be equalsIgnorecase 
//password should be equals.
public class TestStrDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Username : ");
		String uname = sc.next();

		System.out.println("Enter password : ");
		String pass = sc.next();

		if (uname.equalsIgnoreCase("admin") && pass.equals("admin#123")) {
			System.out.println("Welcome Admin !!");
		} else {
			System.err.println("Invalid user credential !!");
		}
		System.out.println("main method ended !!");
	}
}
