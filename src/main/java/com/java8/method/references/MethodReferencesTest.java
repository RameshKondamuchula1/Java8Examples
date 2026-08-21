package com.java8.method.references;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethodReferencesTest {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
		int result = numbers.stream()
		                    .reduce(1, MethodClass::multiply);
		
		System.out.println(result);
		
		List<MethodClass> listOfNames = List.of(new MethodClass("Ramesh"), new MethodClass("Mansi"), new MethodClass("ITI"));
		
		List<String> names = listOfNames.stream()
                .map(MethodClass::getName)//Intermediate operator - target should be a Functional Interface in lambdas
                .collect(Collectors.toList());
		
		List<String> names2 = listOfNames.stream()
                .map(MethodClass::getName2)//Intermediate operator- target should be a Functional Interface in lambdas
                .collect(Collectors.toList());
		
		listOfNames.forEach(MethodClass::getName);//Terminator operator here target is not a Functional Interface
	}

	
}
