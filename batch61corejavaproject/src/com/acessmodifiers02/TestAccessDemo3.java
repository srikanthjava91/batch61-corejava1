package com.acessmodifiers02;

import com.accessmodifiers01.TestAccessDemo1;

public class TestAccessDemo3 extends TestAccessDemo1 {
	
	//Native methods do not specify a body
	native void method1();

	public static void main(String[] args) {
		System.out.println("main method started from TestACcessDemo3");

		TestAccessDemo1 t1 = new TestAccessDemo1();
		System.out.println("********");
		// Accessing public data members outside of the packages directly.
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

//		System.out.println("********");
//		// Accessing protected data members outside of the package is not possible.
//		System.out.println(t1.a4);
//		System.out.println(t1.name4);
//		t1.method4();

		TestAccessDemo3 t3 = new TestAccessDemo3();
		System.out.println("********");
		// Accessing protected data members outside of the package is possible by using
		// subclass object reference only.
		System.out.println(t3.a4);
		System.out.println(t3.name4);
		t3.method4();
//		t3.method1();

		System.out.println("********");
		// Accessing default data members outside of the packages is not possible.
		// Even though, your class is public, we cannot access default data outside
		// package because the data is default.
		// default scope is within the package.
//		System.out.println(t1.a2);
//		System.out.println(t1.name2);
//		t1.method2();

	}

}
