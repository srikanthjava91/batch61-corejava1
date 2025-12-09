package com.innerclasses01;

enum OrderStatus {
	PLACED, SHIPPED, DELIVERED, CANCELLED
}

public class Order {
	OrderStatus status;

	public Order(OrderStatus status) {
		this.status = status;
	}

	public void printStatus() {
		System.out.println("Order is currently: " + status);
	}

	public static void main(String[] args) {
		Order order = new Order(OrderStatus.DELIVERED);
		order.printStatus();
	}
}
