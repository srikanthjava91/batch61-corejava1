package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestCricketerDemo {

	public static void main(String[] args) {

		Cricketer c1 = new Cricketer(7, "MSD", 1000000.00, 3);
		Cricketer c2 = new Cricketer(18, "Virat", 4000000.00, 2);
		Cricketer c3 = new Cricketer(45, "Rohit", 5000000.00, 1);
		Cricketer c4 = new Cricketer(1, "Rahul", 6000000.00, 4);
		Cricketer c5 = new Cricketer(8, "Jadeja", 2000000.00, 5);
		Cricketer c6 = new Cricketer(77, "Gill", 3000000.00, 6);

		List<Cricketer> crickList = new ArrayList<>();
		crickList.add(c1);
		crickList.add(c2);
		crickList.add(c3);
		crickList.add(c4);
		crickList.add(c5);
		crickList.add(c6);

		Collections.sort(crickList);
		for (Cricketer c : crickList) {
			System.out.println(c);
		}

	}

}
