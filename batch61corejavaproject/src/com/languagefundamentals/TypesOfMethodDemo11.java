package com.languagefundamentals;

class Employee {
	int eid = 7;
	String ename = "MSD";
	double esal = 10000.00;
	Address eaddress = new Address();

}

class Address {
	int flat = 123;;
	String plot = "77-7-M";
	String city = "Ranchi";
	String state = "Jharkand";
	long pincode = 500090;
}

public class TypesOfMethodDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		TypesOfMethodDemo11 t = new TypesOfMethodDemo11();
		
		Employee e = new Employee();
		t.displayEmpDetail(e); // Call by reference

	}

	void displayEmpDetail(Employee emp) {
		System.out.println("EMployee Id : " + emp.eid);
		System.out.println("EMployee Name : " + emp.ename);
		System.out.println("EMployee Sal : " + emp.esal);
		System.out.println("EMployee Address ***********");
		System.out.println("EMployee flat : " + emp.eaddress.flat);
		System.out.println("Employee plot : " + emp.eaddress.plot);
		System.out.println("EMployee Street : " + emp.eaddress.city);
		System.out.println("EMployee State : " + emp.eaddress.state);

	}

}
