package com.constructors;

public class Vehicle1 {

	String name;
	String brand;
	double price;

	public Vehicle1() {
		System.out.println("no arg constructor from vehicle1");
	}

	public Vehicle1(String name, String brand, double price) {
		this.name = name;
		this.brand = brand;
		this.price = price;
	}

	public static void main(String[] args) {
		System.out.println("main method from vehicle class !");
	}

}

class Bike extends Vehicle1 {

	public Bike(String name, String brand, double price) {

		super(name, brand, price);
	}

	public Bike() {
		System.out.println("no arg constructor from Bike ");
	}

	public static void main(String[] args) {
		System.out.println("main method from Bike class ");

		Bike b1 = new Bike();

		Bike b = new Bike("Classic", "RE", 300000.00);
		System.out.println(b.name);
		System.out.println(b.brand);
		System.out.println(b.price);
	}

}
