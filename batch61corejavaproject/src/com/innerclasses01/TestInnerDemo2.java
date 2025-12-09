package com.innerclasses01;

class Country {

	class State {
		String name = "Telangana";

		void show() {
			System.out.println("State Name : " + name);
		}

	}
}

public class TestInnerDemo2 {

	public static void main(String[] args) {

		Country.State s = new Country().new State();
		s.show();

		Country c = new Country();
		Country.State s1 = c.new State();
		s1.show();

		new Country().new State().show();

	}

}
