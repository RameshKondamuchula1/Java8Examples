package com.java8.Interface.Default.methods;

@FunctionalInterface
public interface FInterface {
	
	/*
	 * static void setName() {
	 * 
	 * }
	 */
	/*
	 * default void setName() {
	 * 
	 * }
	 */
	
	void setName();
	
}



/*
 * We can not create default or static methods in functional interface if we
 * declare it with @FunctionalInterface. FunctionalInterface means a single
 * abstract method, creating default or static methods in functional interface
 * is not a best practice.
 */