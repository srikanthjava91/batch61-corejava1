package com.collectionsframework;

import java.util.LinkedList;
import java.util.Queue;

public class TestQueueDemo2 {

	public static void main(String[] args) {

		Queue<Integer> q1 = new LinkedList<>();

//		q1.offer(9);
//		q1.offer(18);
//		q1.offer(45);
//		q1.offer(72);
//		q1.offer(7);
//		q1.offer(77);
//		q1.offer(1);
//		q1.offer(8);
		
		System.out.println(q1.poll());
		System.out.println(q1.peek());
		System.out.println(q1);
		

	}

}
