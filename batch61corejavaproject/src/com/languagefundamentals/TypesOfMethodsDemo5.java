package com.languagefundamentals;

import java.util.Scanner;

//WAP to print employee details with methods.

public class TypesOfMethodsDemo5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your ID ");
		int id = sc.nextInt();

		sc.nextLine();
		System.out.println("Can you please Enter your full name");
		String fnm = sc.nextLine();

		System.out.println("Enter Gender info : ");// Male
		char c = sc.next().charAt(0);// M

		System.out.println("Employee Salary : ");
		double sal = sc.nextDouble();

		System.out.println("Enter your mobile number : ");
		long phone = sc.nextLong();

		System.out.println("******* Employee Details **********");
		getEmpName(fnm);
		getEmpId(id);
		empGen(c);
		empSal(sal);
		empPhone(phone);

	}

	private static void empPhone(long phone) {
		System.out.println("EMployee phone number :" + phone);

	}

	static void empSal(double sal) {
		System.out.println("Employee Salaray : " + sal);
	}

	static void empGen(char c) {
		System.out.println("employee Gender : " + c);
	}

	static void getEmpId(int id) {
		System.out.println("Enployee ID :" + id);
	}

	static void getEmpName(String name) {
		System.out.println("Employee Name : " + name);
	}

}
