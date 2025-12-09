package com.stringhandling;

import java.util.Scanner;

//Q) WAP to print the String in a reverse order ..? 
// input : Hello 
// output : olleH
//Q) WAP the Given String is Palindrome or not ..? 
public class TestStrDemo5 {

	static String revStr(String str) {
		String rstr = "";
		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i); // H e l l o
			rstr = c + rstr;// olleH
		}

		return rstr;
	}

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String str = sc.nextLine();

		// Calling a method by passing a value / ref
		String rstr = revStr(str);
		System.out.println("Reverse String of a given String is : " + rstr);
		
		if(str.equalsIgnoreCase(rstr)) {
			System.out.println("The Given String is Palindrome !!");
		}else {
			System.out.println("The Given String is not a  Palindrome !!");
		}

	}

}
