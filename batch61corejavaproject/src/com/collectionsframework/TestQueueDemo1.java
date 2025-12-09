package com.collectionsframework;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo1 {

	public static void main(String[] args) {

		Queue<Integer> q1 = new LinkedList<>();
		
//		Inserts the specified element into this queue 
//		if it is possible to do so immediately 
//		without violating capacity restrictions, 
//		returning true upon success and throwing an IllegalStateException 
//		if no space is currently available.
		
		q1.add(10);
		q1.add(5);
		q1.add(15);
		q1.add(2);
		q1.add(50);
		q1.add(25);

//Retrieves, but does not remove, the head of this queue. 
//This method differs from peek only in that 
//it throws an exception if this queue is empty.	
		System.out.println(q1.element());// 10
//Retrieves and removes the head of this queue. 
//This method differs from poll() only in that 
//it throws an exception if this queue is empty.
//Returns:the head of this queue
//Throws:
//NoSuchElementException - if this queue is empty
		System.out.println(q1.remove());// 10
		System.out.println(q1);// 5 15 2 50 25

	}

}
