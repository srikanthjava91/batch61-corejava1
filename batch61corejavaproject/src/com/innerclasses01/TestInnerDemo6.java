package com.innerclasses01;

abstract class Animal {
	abstract void sound();
}

interface Vehicle {
	void showDetails();
}

public class TestInnerDemo6 {
	public static void main(String[] args) {

		Vehicle car = new Vehicle() {
			@Override
			public void showDetails() {
				System.out.println("Car color is RED ");
			}
		};
		
		car.showDetails();

		Animal a1 = new Animal() {
			@Override
			void sound() {
				System.out.println("Bow bow !");
			}

		};

		a1.sound();
	}
}
