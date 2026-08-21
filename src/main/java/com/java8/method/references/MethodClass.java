package com.java8.method.references;

public class MethodClass {

	private String name;
	
	public MethodClass(String name) {
        this.name = name;
	}
	
	/*
	 * Instance method references are cool because they let you refer to a method of
	 * an instance of a particular object. The syntax for this is instance::method.
	 */
	
	
	public String getName() {
		 return name;
	}
	
	/*
	 * Static method references in Java 8 are pretty slick. They allow you to refer
	 * to methods without executing them, making your code concise and readable.
	 * They use the ClassName::methodName syntax.
	 * the target would be a Functional Interface.
	 */
	
	public static int multiply(int a, int b) {
        return a * b;
    }	
	
	protected String getName2() {
		return name;
	}
}
