package com.java8features02;

import java.util.function.Predicate;

public class TestJ8Demo11 {

	public static void main(String[] args) {

		Predicate<Integer> isEven = (a) -> a % 2 == 0;
		Predicate<Integer> isGreaterThan10 = (a) -> a > 10;
		
		Predicate<Integer> isEvenAndGreaterThan10 = isEven.and(isGreaterThan10);
		Predicate<Integer> isEvenOrGreaterThan10 = isEven.or(isGreaterThan10);
		Predicate<Integer> isNotEven = isEven.negate();
		
		System.out.println(isEven.test(6));//true
		System.out.println(isGreaterThan10.test(12));//true
		
		System.out.println(isEvenAndGreaterThan10.test(12));//true
		System.out.println(isEvenOrGreaterThan10.test(8));//true
		
		System.out.println(isNotEven.test(10));//false

	}

}
