package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class TesJ8Demo11 {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(30, 45, 52, 90, 90, 81, 65,30,30);
//		Consumer<Integer> c = i -> {
//			System.out.println("Square of Two numbers :" + (i * i));
//		};
//		l.stream().forEach(c);
//		l.stream().forEach(System.out::println);
//		System.out.println("***************");
		
		
		List<Integer> l1 = l.stream().distinct().collect(Collectors.toList());
		System.out.println(l1);
		long count = l1.stream().count();
		
		System.out.println(count);
		System.out.println("List without sort ");
		System.out.println(l);
		
		
//		// Sorting Order
		List<Integer> sortedList1 = l.stream().sorted().distinct().collect(Collectors.toList());
		System.out.println("Ascending Sortedlist : " + sortedList1);

		
		// Sorting Order 2
		List<Integer> sortedList2 = l.stream()
									 .distinct()
									 .sorted((i1, i2) -> i1 < i2 ? 1 : i1 > i2 ? -1 : 0)
				.collect(Collectors.toList());
		System.out.println("Descending Sortedlist : " + sortedList2);
		
		
		Optional<Integer> o = l.stream().min((i1, i2) -> i1.compareTo(i2));
		System.out.println(o);
		
		Optional<Integer> o1 = l.stream().max((i1, i2) -> i1.compareTo(i2));
		System.out.println(o1);
		
//		// updateList1 with filter
		System.out.println("Updated with filter : ");
		List<Integer> updateList1 = l.stream()
									 .filter(i -> i > 45)
									 .sorted()
									 .collect(Collectors.toList());
		System.out.println();
		for (int i : updateList1) {
			System.out.print(i + " ");
		}
		
		
		System.out.println();
		System.out.println("Updated with map : ");
		List<Integer> updateList2 = l.stream()
									 .map(i -> i + 5)
									 .sorted().collect(Collectors.toList());
		
		updateList2.stream().forEach(System.out::println);
//		System.out.println();
//		for (int i : updateList2) {
//			System.out.print(i + " ");
//		}
	}


}
