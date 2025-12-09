package com.innerclasses01;

class TestOuter1 {

	class TestInner1 {
		void show() {
			System.out.println("Helo show method !!");
		}
	}

}

public class TestInnerDemo1 {

	public static void main(String[] args) {

		// Approach : 1
		TestOuter1 t = new TestOuter1();
		TestOuter1.TestInner1 t1 = new TestOuter1().new TestInner1();
		t1.show();

		// Approach : 2
		TestOuter1.TestInner1 t2 = t.new TestInner1();
		t2.show();
		
		//Approach 3
		new TestOuter1().new TestInner1().show();
		
		

	}

}
