package com.logicalstatements;

import java.util.Scanner;

//WAP to calculate numbers using switch ..? 
public class TestLSDemo8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";

		do {
			System.out.println("Enter a number : ");
			double a = sc.nextDouble();

			System.out.println("Enter b number : ");
			double b = sc.nextDouble();

			System.out.println("Enter a symbol to proceed for calculation like + - * / %");
			String symb = sc.next();

			double result = 0;

			switch (symb) {
			case "+" -> result = a + b;
			case "-" -> result = a - b;
			case "*" -> result = a * b;
			case "/" -> result = a / b;
			case "%" -> result = a % b;
			default -> System.out.println("Invalid symbol to proceed !!");
			}
			
			
			System.out.println("The result is : " + result);
			
			System.out.println("Do you want to continue..? Click Y for yes/ N for no");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));

	}

}
