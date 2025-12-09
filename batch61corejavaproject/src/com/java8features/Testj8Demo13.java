package com.java8features;

import java.util.Optional;

public class Testj8Demo13 {

	public static void main(String[] args) {
		String[] names = new String[5];// 0 1 2 3 4
		names[4] = "SRIKANTHJAVA";

//		for (String name : names) {
//			System.out.println(name.toLowerCase());
//		}

		for (String name : names) {
			Optional<String> value = Optional.ofNullable(name);
			System.out.println(value);
			if (value.isPresent()) {
				System.out.println(name.toLowerCase());
			}
		}
	}

}
