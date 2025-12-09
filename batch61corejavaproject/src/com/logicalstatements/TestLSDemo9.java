package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo9 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter category to proceed");
		String catg = sc.next();

		switch (catg) {
		case "fr" -> {
			System.out.println("Enter fruit value ");
			String fv = sc.next();
			switch (fv) {
			case "ap" -> System.out.println("Apple");
			case "or" -> System.out.println("Orange");
			case "mn" -> System.out.println("Mango");
			case "pnp" -> System.out.println("Pineapple");
			case "gr" -> System.out.println("Grapes");
			default -> System.out.println("Entered fruit is not available ");
			}
		}

		case "veg" -> {
			System.out.println("Enter Vegitable value ");
			String vv = sc.next();
			switch (vv) {
			case "tmt" -> System.out.println("Tomato");
			case "mr" -> System.out.println("Mirchi");
			case "ptt" -> System.out.println("Potato");
			default -> System.out.println("Entered vegitable is not available ");
			}
		}
		default -> System.out.println("Entered catg is not available !");
		}

	}

}
