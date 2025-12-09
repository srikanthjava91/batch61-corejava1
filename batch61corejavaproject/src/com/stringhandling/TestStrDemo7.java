package com.stringhandling;

//What is the Difference between + operator vs concat(Str) ..? 
public class TestStrDemo7 {

	public static void main(String[] args) {
		String s1 = "Srikanth";
		String s2 = "Java";
		System.out.println(s1);// Srikanth
		System.out.println(s1.concat(s2).concat("KPHB").concat("Vcube"));// SrikanthJava
		System.out.println(s1 + s2);// SrikanthJava

		int a = 10;
		int b = 20;
		String c = "Java";
		String c1 = "SQL";

		System.out.println(a + b + c + c1);//30 JavaSQL
		System.out.println(c + c1 + a + b);//JavaSQL1020
		System.out.println(c + c1 + a * b);//JavaSQL

	}
}
