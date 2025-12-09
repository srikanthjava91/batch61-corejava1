package com.collectionsframework;

//POJO
public class Employee {

	int empid;
	String empName;
	double empSal;
	long phone;

	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empName=" + empName + ", empSal=" + empSal + ", phone=" + phone + "]";
	}

	public Employee(int empid, String empName, double empSal, long phone) {
		super();
		this.empid = empid;
		this.empName = empName;
		this.empSal = empSal;
		this.phone = phone;
	}

}
