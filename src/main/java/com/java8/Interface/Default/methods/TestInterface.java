package com.java8.Interface.Default.methods;

public class TestInterface implements InterfaceTest {

	public static void main(String[] args) {
		InterfaceTest  interfaceTest = new TestInterface();
		interfaceTest.polindromeCheck();
		interfaceTest.polindromeCheck2();
		
	}

	@Override
	public void print() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String palindrome(String value) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public void polindromeCheck() {
		System.out.println("Implemented mrethod called");
	}

}
