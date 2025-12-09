package com.languagefundamentals;

import static java.lang.System.out;

public class TestMainDemo1 {

	strictfp synchronized final static public void main(String[] names) {
		System.out.println("main method started !");

		TestMainDemo1 t1 = new TestMainDemo1();
//		for (String a : names) {
//			System.out.println(a);
//		}

		out.println(100);
		out.println(100L);
		out.println(100.5F);
		out.println(t1);
	}
}
