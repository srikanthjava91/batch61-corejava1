package com.constructors;

//Copy Constructors
public class Movie {

	String directorName;
	String heroName;
	String heroineName;
	double budget;
	String moviename;

	public Movie(String directorName) {
		this.directorName = directorName;
	}

	public Movie(Movie a, String heroName, double budget) {
		this.directorName = a.directorName;
		this.heroName = heroName;
		this.budget = budget;

	}

	public Movie(Movie m, String moviename, String heroineName) {

		this.directorName = m.directorName;
		this.heroName = m.heroName;
		this.budget = m.budget;
		this.heroineName = heroineName;
		this.moviename = moviename;

	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		Movie m = new Movie("RajaMouli");
		m.show();

		Movie m1 = new Movie(m, "Mahesh Babu", 5000000000.00);
		m1.show();

		Movie m2 = new Movie(m1, "JamesBond007", "Priyanka Chopra");
		m2.show();

	}

	public void show() {
		System.out.println("Director Name : " + directorName);
		System.out.println("Hero Name :  " + heroName);
		System.out.println("Heroine Name : " + heroineName);
		System.out.println("Budget : " + budget);
		System.out.println("Movie Name : " + moviename);
		System.out.println("******************");
	}

}
