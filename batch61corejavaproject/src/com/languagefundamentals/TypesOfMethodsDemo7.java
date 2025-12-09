package com.languagefundamentals;

import java.util.Scanner;

public class TypesOfMethodsDemo7 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started ");
		TypesOfMethodsDemo7 t = new TypesOfMethodsDemo7();

//		double salary = t.getEmployeeSalaryInfo();
//		double bonus = t.getEmployeeBonusInfo();

//		System.out.println("Employee Total Salary : " + (salary + bonus));

		System.out.println("Total Sal : " + (t.getEmployeeSalaryInfo() + t.getEmployeeBonusInfo()));

	}

	void hello() {

	}

	double getEmployeeSalaryInfo() {
		System.out.println("Enter Salary info ");
		double sal = sc.nextDouble();
		return sal;
	}

	double getEmployeeBonusInfo() {
		System.out.println("Enter Bonus info ");
		double bonus = sc.nextDouble();
		return bonus;
	}

}
