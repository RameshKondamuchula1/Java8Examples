package com.java8.scenarios.ExecutesThreadsInOrder;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceTestOrderExecution {
    public static void main(String[] args) {

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        executorService.submit(() -> System.out.println("Task1"));
        executorService.submit(() -> System.out.println("Task2"));
        executorService.submit(() -> System.out.println("Task3"));

        //executorService.submit("name" -> )

        // Tip: executorService.submit() -> Accept Runnable(Updates the provided object) and Callable(Provide return result)
        // Create more example for above.

        executorService.shutdown();
    }
}
