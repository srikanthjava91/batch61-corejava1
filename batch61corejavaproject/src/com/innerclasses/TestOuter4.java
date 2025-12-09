package com.innerclasses;

//Anonymous Inner Class
//Used when you need to override methods of a class or interface without 
//creating a named subclass.

abstract class Animal {
	abstract void sound();
}

interface Vehicle {
	abstract void getName();
}

public class TestOuter4 {
	public static void main(String[] args) {
		System.out.println("main method strted !");

		//// Anonymous Inner class Implements Vehicle interface
		Vehicle v = new Vehicle() {
			@Override
			public void getName() {
				System.out.println("Vehicle Name is KIA ");
			}
		};

		v.getName();

		// Anonymous Inner class Extends Animal class
		Animal a = new Animal() {
			@Override
			void sound() {
				System.out.println("Meow Meow !");
			}
		};

		a.sound();

	}
}
