package com.java8.method.references;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MethodRefComparator {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
		
		// Using method reference for Comparator 
		Collections.sort(names, String::compareToIgnoreCase);

		System.out.println(names); // Output: [Alice, Bob, Charlie]
	}

}
