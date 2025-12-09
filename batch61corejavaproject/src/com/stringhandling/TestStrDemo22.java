package com.stringhandling;

public class TestStrDemo22 {

	public static void main(String[] args) {

		// Constructs a string buffer with no characters in it and an initial capacity
		// of 16 characters.
		StringBuffer sb = new StringBuffer("Srikanth");
		System.out.println(sb.capacity());// 24

		StringBuffer sb1 = new StringBuffer();//16
		sb1.append("srikanthsrikanth");
		System.out.println(sb1.capacity());//16
		
		StringBuffer sb2 = new StringBuffer();//16
		sb2.append("srikanthsrikanth_srikanthsrikanth_");
		System.out.println(sb2.capacity());//34
		
		StringBuffer sb3 = new StringBuffer();//16
		sb3.append("srikanthsrikanth_srikanthsrikanth_S");
		System.out.println(sb3.capacity());//35
		
		StringBuffer sb4 = new StringBuffer();//16
		sb4.append("srikanthsrikanth_srikanthsrikanth_S");//35
		sb4.append("s");
		sb4.append("s");
		System.out.println(sb4.capacity());

	}

}
