package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo6 {

	public static void main(String[] args) {

//		 Constructs an empty list with an initial capacity of ten.
//		 Q)if you are adding a 11th element then what is the capacity of ArrayList..?
//		ans: 15 
//		 Q)if you are adding a 16th element then what is the capacity of ArrayList..?
//		ans: 22 
//		 Q)if you are adding a 23rd element then what is the capacity of ArrayList..?
//		ans: 33

//		Current Capacity *3/ 2 = 10*3/2 = 15 
		List<Integer> l = new ArrayList<>();
		l.add(1, 10);// IndexOutOfBoundException
//		l.add(10);
//		l.add(6);
//		l.add(5);
//		l.add(15);
//		l.add(0, 50);//// 50 10 6 5 15
//		l.add(7, 70);// IndexOutOfBoundsException

		System.out.println(l.size());// 5
		System.out.println(l);

	}

}
