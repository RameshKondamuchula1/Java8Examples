package com.java8.method.references;

public class MethodRefThread {

	public static void main(String[] args) {
		
		MethodRefThread methodRefThread = new MethodRefThread();
		//Using method reference to call a method that matches Runnable's run() method
		Thread thread = new Thread(methodRefThread::runTask);//This is equal to Runnable run() method 
		thread.start();
		
		Runnable task = methodRefThread::runTask; 
		Thread thread2 = new Thread(task); 
		thread2.start();
	}

	public void runTask() {
		System.out.println("Task is running");
	}
}