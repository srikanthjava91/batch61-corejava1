package com.collectionsframework;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class TestQueueDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Queue<Integer> q1 = new PriorityQueue<>(Comparator.reverseOrder());

		q1.add(5);
		q1.add(4);
		q1.add(1);
		q1.add(2);
		q1.add(3);
		q1.add(6);

		System.out.println(q1);

	}
}
