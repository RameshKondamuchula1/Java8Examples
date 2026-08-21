package com.java8.functional.Interface.lambda;

import java.util.Comparator;
import java.util.List;

public class TestFunctionaInterface {

	private static ExampleFunctionaInterface printPolindromNames = name -> {

		if(new StringBuilder(name).reverse().toString().equals(name)) {
			System.out.println(name);
		}
	};

	public static void main(String[] args) {
		
		List<String> listOfNames = List.of("Ramesh", "Masni", "Vikas", "ITI", "Vidwath");
		//listOfNames.forEach(null);//Iterable interface - forEach and spliterator -- List ext
		listOfNames.stream().forEach(name -> printPolindromNames.polidromeCheck(name));
		String name = listOfNames.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(name);
	}
}

/**
1. Lambda expressions in Java were introduced in Java 8 as part of the Java Streams API and functional programming features, Lambda expressions help simplify the 
   anonymous class implementation syntax for creating and using functional interfaces in a concise way without creating any instance 
   or implementation classes for Functional Interfaces.

2. Syntax: (parameters) -> { body of the expression }. in lambda expressions input are optional () -> {};  
   here () indicates optional or empty input.

3. The verbosity of anonymous inner classes is replaced with a concise syntax.(Shortened easy to understand and meaningful code)

4. Developers can write cleaner and more efficient code using lambdas, especially in scenarios like filtering, mapping(transform), or 
   reducing collections of data.

5. Streams API: Lambdas are integral to the Streams API, which allows for functional-style operations on collections, such as map-reduce, 
   filtering, or sorting.

6. Parallel Processing: Lambda expressions, combined with the Streams API, make it easier to write parallel processinng code, 
   which can improving performance.

**/


