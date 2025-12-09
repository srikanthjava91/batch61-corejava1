package com.multithreading;

class BookMySeats {

	int totalTickets = 100;

	synchronized void bookSeats(int seats) {
		if (seats <= totalTickets) {
			System.out.println("Your Tickets Booked SUccessfully : " + seats);
			totalTickets = totalTickets - seats;
			System.out.println("Reamining available Tickets : " + totalTickets);
		} else {
			System.err.println("Tickets have been sold out !");
			System.err.println("Available Tickets : " + totalTickets);
		}

	}

}

public class BookMyMovieApp extends Thread {

	static BookMySeats b;
	int seats;

	@Override
	public void run() {
		b.bookSeats(seats);
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		b = new BookMySeats();

		BookMyMovieApp srikanth = new BookMyMovieApp();
		srikanth.seats = 6;
		srikanth.start();

		BookMyMovieApp srinivas = new BookMyMovieApp();
		srinivas.seats = 6;
		srinivas.start();

		BookMyMovieApp vamsi = new BookMyMovieApp();
		vamsi.seats = 4;
		vamsi.start();

		System.out.println("main method ended !");
	}

}
