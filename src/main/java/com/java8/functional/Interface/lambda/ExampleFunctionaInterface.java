package com.java8.functional.Interface.lambda;

@FunctionalInterface
public interface ExampleFunctionaInterface {

	void polidromeCheck(String name);
}

//1. Contains only one abstract method
//2. annotated with @FunctionalInterface - this annotation is optional, Best practice is using it on interface otherwise if
//any other developer added one more abstract method, then it loses Functional Interface nature.
//3. If we try to give one more abstract or default method to the functional interface it throws compilation error if
// only is we declare it annotation @FunctionalInterface.
//4. Java provided functional interface are Runnable, Callable, Comparator, Function, Predicate, Consumer,
// Supplier and Comparable
//5. It can be used in Functional style programming(Lambda expressions)
//
//
//