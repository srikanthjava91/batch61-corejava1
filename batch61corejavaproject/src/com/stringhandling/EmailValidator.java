package com.stringhandling;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class EmailValidator {

	// A practical regex for most use-cases (allows common local-part chars and
	// domain with TLD length >= 2)
	private static final String EMAIL_REGEX = 
			"^[0-9]+";
//			+ "@[A-Za-z0-9.-]+"
//			+ "\\.[A-Za-z]{10,}$";

	// Pre-compile Pattern for performance if validating many emails
	private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

	// Method using Pattern and Matcher
	public static boolean isValidEmail(String email) {
		if (email == null)
			return false;
		Matcher matcher = EMAIL_PATTERN.matcher(email);
		return matcher.matches();
	}

	// Simpler method using String.matches (recompiles regex each call — ok for
	// small usage)
	public static boolean isValidEmailSimple(String email) {
		if (email == null)
			return false;
		return email.matches(EMAIL_REGEX);
	}

	// Demo
	public static void main(String[] args) {
		String[] tests = { "john.doe@example.com", 
							"user+label@sub.domain.co", 
							"invalid-email@",
							"another.invalid@domain..com", 
							"name@domain", null, "user_name@domain.travel",
							"srikanth@gmail.co","9972677655888888" };

		for (String e : tests) {
			System.out.printf("%-30s -> %s%n", e, isValidEmail(e));
		}
	}
}
