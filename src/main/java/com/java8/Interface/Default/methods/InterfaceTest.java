package com.java8.Interface.Default.methods;

public interface InterfaceTest {

	void print();
	String palindrome(String value);

	static final String VALUE = "Ramesh";//Static variables should be initialized and Methods should have body

	public static void setValue() {
		System.out.println(VALUE);
	}

	String VALUES = "Ramesh";// Scope od the variable is public here.

	default void polindromeCheck() {
		System.out.println("InterfaceTest method called");
	}
	
	default void polindromeCheck2() {
		System.out.println("InterfaceTest method called");
	}

	private void test() {
       System.out.println(VALUES);
	}
	
}

/*
 * Java 8 brought default methods to interfaces to tackle a few key challenges.
 * Mainly, they allowed interfaces to evolve without breaking existing code.
 * Before this, adding new methods to an interface would break all implementing
 * classes. With default methods, new functionality could be added while
 * providing a default implementation, ensuring backward compatibility.
 * 
 * Can We Override Default Method in Java?
  ANS:: It is not mandatory to override the default method interface in Java.
  *
  * default methods are allowed but not variables
  * private methods allowed but not variables
  * static methods and variable are allowed
  *
 */
