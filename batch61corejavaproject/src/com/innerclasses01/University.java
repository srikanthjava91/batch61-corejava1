package com.innerclasses01;

enum Department {
	CS("Computer Science"), ME("Mechanical Engineering"), EE("Electrical Engineering");

	private final String fullName;

	Department(String fullName) {
		this.fullName = fullName;
	}

	public String getFullName() {
		return fullName;
	}
}

public class University {
	public static void main(String[] args) {
		for (Department d : Department.values()) {
			System.out.println(d + " : " + d.getFullName());
		}
	}
}
