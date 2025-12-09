package com.stringhandling;

public class TestStrDemo23 {

	public static void main(String[] args) {

		StringBuffer sb5 = new StringBuffer();// 16
		sb5.ensureCapacity(10);
		System.out.println(sb5.capacity());// 16

//		sb5.ensureCapacity(17);
//		System.out.println(sb5.capacity());// 34

		sb5.ensureCapacity(100);
		System.out.println(sb5.capacity());//100

		StringBuffer sb4 = new StringBuffer("Java");
		System.out.println(sb4.reverse());
		System.out.println(sb4.delete(1, 3));
		System.out.println(sb4.deleteCharAt(1));

		StringBuffer sb1 = new StringBuffer("Java");
		System.out.println(sb1.capacity());// 20

		StringBuffer sb2 = new StringBuffer("Java");
		sb2.append("Sriaknthsrikanth_Sriaknthsrikanth_Srikanth");
		sb2.append("Srikanth");
		System.out.println(sb2.capacity());// 94

	}

}
