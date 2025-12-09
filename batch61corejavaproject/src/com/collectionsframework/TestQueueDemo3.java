package com.collectionsframework;

import java.util.Deque;
import java.util.LinkedList;

public class TestQueueDemo3 {

	public static void main(String[] args) {

		Deque<Integer> dq = new LinkedList<>();

		dq.offer(9);
		dq.offer(18);
		dq.offer(45);
		dq.offer(72);
		dq.offer(7);
		dq.offer(77);
		dq.offer(1);
		dq.offer(8);

		dq.addFirst(55);
		dq.addLast(66);
		dq.pollFirst();
		dq.pollLast();
		System.out.println(dq);

	}

}
