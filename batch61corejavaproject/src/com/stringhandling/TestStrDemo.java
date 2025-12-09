package com.stringhandling;

public class TestStrDemo {

	public static void main(String[] args) {

//		SCP :String constant Pool 
//		Which is a special memory from heap area.

		// 1 Object
		String s1 = "Virat";
		System.out.println(s1);

		// 0 objects created
		String s2 = "Virat";
		System.out.println(s2);

		// 1 object created
		String s3 = "Kohli";
		System.out.println(s3);

		// Heap memory : 2 objects
		// 1 is from SCP + 1 is from Heap
		String s4 = new String("Srikanth");
		System.out.println(s4);

		// 0 objects
		String s5 = "Srikanth";
		System.out.println(s5);

		System.out.println(s4 == s5);
		System.out.println(s4.equalsIgnoreCase(s5));

		// 1 object
		String s6 = new String("Virat");
		
		
		System.out.println("****************");
		s1 = "King";
		System.out.println(s1);
		System.out.println(s2);
		

	}
}
