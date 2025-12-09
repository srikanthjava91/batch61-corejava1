package com.stringhandling;

import java.util.Scanner;

//WAP to find Digit count, charCount, Vowels, Consonants ..? 
//Vowels : a e i o u 
//Consonants : 
public class TestStrDemo12 {

	public static void main(String[] args) {

		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.nextLine().toLowerCase();// Java --> 0 1 2 3

		System.out.println(str.hashCode());

		int digitCount = 0;
		int charCount = 0;
		int vCount = 0;
		int cCount = 0;

		char[] ch = str.toCharArray();

		for (char c : ch) {
			if (Character.isLetter(c) || c == ' ') {
				charCount++;

				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
					vCount++;
				} else {
					if (c == ' ') {

					} else {
						cCount++;
					}
				}

			} else {
				digitCount++;
			}
		}

		System.out.println("Character Count : " + charCount);
		System.out.println("DIgit count : " + digitCount);
		System.out.println("Vowels Count : " + vCount);
		System.out.println("Consonant Count  : " + cCount);

		sc.close();

	}
}
