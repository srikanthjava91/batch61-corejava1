package com.constructors;

class Vehicle {
	String name;

	Vehicle() {
		name = "Sonet";
	}

	public static void main(String[] args) {
		System.out.println("Vehicle class main method called!");
	}

}

public class Car extends Vehicle {

	public static void main(String[] args) {
		System.out.println("Car class main method called!");

		Car c = new Car();
		System.out.println(c.name);

	}

}
