package com.languagefundamentals;

import java.util.Scanner;

public class TypesOfMethodDemo10 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		Scanner s = new Scanner(System.in);
		System.out.println("Enter base value : ");
		double b = s.nextDouble();

		System.out.println("Enter height value : ");
		double h = s.nextDouble();

		TypesOfMethodDemo10 t = new TypesOfMethodDemo10();
		double areaT = t.findAreaOfTraingle(b, h);
		System.out.println("Area of Traingle : " + areaT);

		System.out.println("***************");

		System.out.println("Enter l value : ");
		double l = s.nextDouble();

		System.out.println("Enter b value : ");
		double b1 = s.nextDouble();

		double areaR = t.findAreaOfRectangle(l, b1);
		System.out.println("Area of Rectangle : " + areaR);

		System.out.println("Enter radius : ");
		double r = s.nextDouble();

		double areaC = t.findAreaOfCircle(r);
		System.out.println("Area of Circle : " + areaC);

		System.out.println("main method ended ");
	}

	double findAreaOfTraingle(double b, double h) {
		double resultT = 0.0;
		resultT = b * h / 2;
		return resultT;
	}

	double findAreaOfRectangle(double l, double b) {
		double resultR = 0.0;
		resultR = l * b;
		return resultR;

	}

	double findAreaOfCircle(double r) {
		double resultC = 0;
		resultC = Math.PI * r * r;
		return resultC;
	}

}
