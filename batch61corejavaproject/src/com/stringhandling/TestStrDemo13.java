package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo13 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.nextLine();// Srikanth Java
		System.out.println(str.indexOf('a'));// 4
		System.out.println(str.indexOf('a', str.indexOf('a', str.indexOf('a') + 1) + 1));

		String str1 = "Srikanth";
		System.out.println(str1.indexOf("ant"));

	}

}
