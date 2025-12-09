package com.java8features;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestJ8Demo14 {

	static final String OLD_FORMAT = "dd/MM/yyyy";
	static final String NEW_FORMAT = "yyyy-MM-dd";

	public static void main(String[] args) throws ParseException {
		long millis = System.currentTimeMillis();
		System.out.println(millis);
		
		Date date = new Date(millis);
		Date date1 = new Date();
		
		System.out.println("Date : " + date);
		System.out.println("Date 1 : " + date1);
		
//		String s = "123";
//		int s1 = Integer.parseInt(s);
//		System.out.println(s1 + 10);

		String oldDateString = "08/12/2025";
		String newDateString;
		SimpleDateFormat sdf = new SimpleDateFormat(OLD_FORMAT);
//		// String to Date
		Date d = sdf.parse(oldDateString);// text to Date - parse
//
		sdf.applyPattern(NEW_FORMAT);
		newDateString = sdf.format(d);// Date to text - format
		
		System.out.println("old Date : " + oldDateString);
		System.out.println("new Date : " + newDateString);
	}

}
