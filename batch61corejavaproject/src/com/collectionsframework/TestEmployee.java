package com.collectionsframework;

import java.util.LinkedList;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {
		System.out.println("main method started ");
		System.out.println("Representing List of Employees ");

		Employee emp1 = new Employee(4, "Abhishek", 300000.00, 9999999999L);
		Employee emp2 = new Employee(72, "Tilak", 200000.00, 9999999888L);
		Employee emp3 = new Employee(63, "SKY", 500000.00, 9999999666L);
		Employee emp4 = new Employee(33, "Hardhik", 800000.00, 9993333333L);
		Employee emp5 = new Employee(7, "Dhoni", 7700000.00, 7777777777L);
		Employee emp6 = new Employee(18, "Virat", 8800000.00, 9999999998L);
		Employee emp7 = new Employee(45, "Rohit", 55000000.00, 9999444555L);

		List<Employee> empList = new LinkedList<>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		empList.add(emp5);
		empList.add(emp6);
		empList.add(emp7);

//		System.out.println(empList);

		for (Employee emp : empList) {
			System.out.println(emp);
		}
	}
}
