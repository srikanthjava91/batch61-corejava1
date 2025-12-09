package com.accessmodifiers01;

public class TestAccessDemo1 {

//	// private No-arg constructor
//	private TestAccessDemo1() {
//
//	}

//	TestAccessDemo1(){
//		
//	}

	static {
		System.out.println("Hello Static block !");
	}

	{
		System.out.println("Hello instance block ");
	}

	// private data members
	private int a1 = 10;
	private String name1 = "Sachin";

	private void method1() {
		System.out.println("Hello method1!");
	}

	// default data members
	int a2 = 18;
	String name2 = "Kohli";

	void method2() {
		System.out.println("Hello method1!");
	}

	// public data members
	public int a3 = 45;
	public String name3 = "Rohit";

	public void method3() {
		System.out.println("Hello method3");
	}

	// protected data members
	protected int a4 = 77;
	public String name4 = "Gill";

	protected void method4() {
		System.out.println("Hello method4");
	}

	public static void main(String[] args) {
		System.out.println("main method started TestAcessDemo1");

		TestAccessDemo1 t1 = new TestAccessDemo1();

		// Accessing private data members within the class
		System.out.println(t1.a1);
		System.out.println(t1.name1);
		t1.method1();

		System.out.println("********");
		// Accessing default data members within the class
		System.out.println(t1.a2);
		System.out.println(t1.name2);
		t1.method2();

		System.out.println("********");
		// Accessing public data members within the class
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		System.out.println("********");
		// Accessing protected data members within the class
		System.out.println(t1.a4);
		System.out.println(t1.name4);
		t1.method4();

	}

}
