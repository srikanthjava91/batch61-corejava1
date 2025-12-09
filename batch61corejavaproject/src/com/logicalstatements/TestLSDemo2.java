package com.logicalstatements;

//== operator always check the address of the object
//.equals always checks the content of String Object
public class TestLSDemo2 {

	public static void main(String[] args) {
		String s = "Java";// SCP
		String s1 = "Java";
		String s2 = new String("Java");// Heap

		if (s == s2) {
			System.out.println("Both are same ");
		} else {
			System.out.println("Both are not same !");
		}

		if (s.equals(s2)) {
			System.out.println("Both are same ");
		} else {
			System.out.println("Both are not same ");
		}
	}

}
