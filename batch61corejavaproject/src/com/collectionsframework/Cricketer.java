package com.collectionsframework;

public class Cricketer implements Comparable<Cricketer> {

	int jno;
	String name;
	double salary;
	int rank;

	@Override
	public String toString() {
		return "Cricketer [jno=" + jno + ", name=" + name + ", salary=" + salary + ", rank=" + rank + "]";
	}

	public Cricketer(int jno, String name, double salary, int rank) {
		this.jno = jno;
		this.name = name;
		this.salary = salary;
		this.rank = rank;
	}

	@Override
	public int compareTo(Cricketer o) {

//		return this.name.compareTo(o.name);

		if (this.rank < o.rank) {
			return 1;
		} else if (this.rank > o.rank) {
			return -1;
		} else {
			return 0;
		}

	}
}
