package com.stringhandling;

import java.util.Scanner;

//WAP to print Reverse String using toCharArray() method ..? 
public class TestStrDemo11 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.next();// Java --> 0 1 2 3

		char[] ch = str.toCharArray();
		String revStr = "";

		for (int i = str.length() - 1; i >= 0; i--) {
			revStr = revStr + ch[i];
		}

		System.out.println("Reverse Of a Given String is  : " + revStr);

	}

}
