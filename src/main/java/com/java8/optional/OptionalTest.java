package com.java8.optional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class OptionalTest {

	static Optional<String> optional3 = Optional.ofNullable(null);
	public static void main(String[] args) {
		
		List<String> listOfNames = List.of("Ramesh", "Masni", "Vikas", "ITI", "Vidwath");
		Optional<String> optional1 = listOfNames.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		if(!optional1.isEmpty()) {
			System.out.println(optional1.get());
		}
		
		Optional<String> optional2 = listOfNames.stream().sorted(Comparator.reverseOrder()).skip(5).findFirst();
		String name3 = optional2.orElse("Java");

		//optional2.ifPresentOrElse(Optional.empty());

		System.out.println(name3);

		System.out.println(optional3);
		optional3 = Optional.ofNullable("Java");
		System.out.println(optional3.get());
		optional2 = Optional.ofNullable("Java");
		Optional<String> optFilter = optional2.filter(opt -> opt.equals(optional3.get()));
		System.out.println(optFilter.get());	
		
	}

}

/*
 * Introduced in Java 8 Used to avoid NullPointerException. 
 * It has isPresent() and isEmpty() methods which are used null check before accessing it.This 
 * feature can give us clean code. 
 * Has static constructors like of() and onNullable() to create optional object. It will support FunctionalInterfaces
 * like filter() map() flatMap(). these operations can perform on value present in the Optional
 */







