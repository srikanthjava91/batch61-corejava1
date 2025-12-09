package com.constructors;

class Test {
	public static void main(String[] args) {
		Employee e = new Employee();
	}
}

public class Employee {

	int eid;
	String fname;
	String lname;
	String uname;
	double esal;

	Employee() {
		System.out.println("no arg constructor !");
		this.eid = 1;
		this.esal = 100;
	}

	public Employee(int eid, String fname, String lname, String uname, double esal) {
		this.eid = eid;
		this.fname = fname;
		this.lname = lname;
		this.uname = uname;
		this.esal = esal;
	}

	protected Employee(int eid, String fname, double esal) {
		this.eid = eid;
		this.fname = fname;
		this.esal = esal;
	}

	public static void main(String[] args) {

		Employee e = new Employee();
		e.display();

		Employee e1 = new Employee(2, "Swamy", 500000.00);
		e1.display();

		Employee e2 = new Employee(3, "Aditya", 600000.00);
		e2.display();

		Employee e3 = new Employee(3, "Ramesh", 700000.00);
		e3.display();

		Employee e4 = new Employee(4, "Sai Prasanna", "S", "sps", 600000.00);
		e4.display();

	}

	void display() {
		System.out.println(eid);
		System.out.println(fname);
		System.out.println(lname);
		System.out.println(uname);
		System.out.println(esal);
		System.out.println("******************");
	}

}
