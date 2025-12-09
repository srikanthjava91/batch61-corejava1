package com.logicalstatements;

import java.util.Scanner;

//Nested if else & else if 
public class TestLSDemo5 {

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Matrimonial website !");
		Scanner sc = new Scanner(System.in);

		System.out.println("Can you please Enter your Salary and Assets information ");

		System.out.println("Enter Salaray : ");
		double salary = sc.nextDouble();

		System.out.println("Enter assets info  INR: ");
		double props = sc.nextDouble();

		if (salary >= 2000000.00 && props >= 50000000.00) {
			System.out.println("Okay !! We can talk ");

			System.out.println("Can you please enter your name: ");
			sc.nextLine();
			String name = sc.nextLine();

			System.out.println("Can you plese enter your age : ");
			int age = sc.nextInt();

			if (age <= 27 && age >= 24) {
				System.out.println("Okay !! ");

				System.out.println("Can you please enter your height : ");
				float height = sc.nextFloat();

				if (height >= 5.6 && height <= 6.1) {
					System.out.println("Yes !! Can you please enter your weight ");

					double weight = sc.nextDouble();

					if (weight <= 70 && weight >= 60) {
						System.out.println("Okay !! Do you have siblings ");

						boolean siblingStatus = sc.nextBoolean();

						if (!siblingStatus) {
							System.out.println("Okay !! we will catch you later ");
						} else {
							System.out.println("Sorry !!! ");
						}
					}

				} else {
					System.out.println("you are too short or too long, not matching woth our profile");
				}

			} else {
				System.out.println("sorry your age is not matching with oiur profile!!");
			}

		} else {
			System.out.println("Sorry !!");

		}

	}
}
