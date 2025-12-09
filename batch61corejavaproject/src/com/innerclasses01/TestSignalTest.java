package com.innerclasses01;

enum TrafficLight {
	RED, YELLOW, GREEN
}

public class TestSignalTest {

	public static void main(String[] args) {
		TrafficLight signal = TrafficLight.YELLOW;

		switch (signal) {
		case RED -> System.out.println("STOP");
		case GREEN -> System.out.println("GO");
		case YELLOW -> System.out.println("Wait");
		}

	}

}
