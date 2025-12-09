package com.stringhandling;

public class TestStrDemo19 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		String[] names = { "Abhishek", "Gill", "Dube", "Jadeja", "KulDeep", "Bhumra", "SKY", "Tilak", "Hardik", "Varun",
				"Srikanth" };

		for (String name : names) {
			if (name.toLowerCase().startsWith("sr") || name.toUpperCase().endsWith("K")
					|| name.toLowerCase().contains("r")) {
				System.out.println(name);
			}
		}

	}

}
