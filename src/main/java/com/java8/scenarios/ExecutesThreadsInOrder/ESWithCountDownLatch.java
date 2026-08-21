package com.java8.scenarios.ExecutesThreadsInOrder;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ESWithCountDownLatch {
    public static void main(String[] args) {
        ExecutorService es = Executors.newFixedThreadPool(3);

        CountDownLatch latch1 = new CountDownLatch(1);
        CountDownLatch latch2 = new CountDownLatch(1);

        es.submit(() -> {
            System.out.println("Task1");
            latch1.countDown();// Signal the task1 completion
            //System.out.println("Task1 Post");
        });

        es.submit(() -> {
            try {
                latch1.wait();// Waits for task1 completion
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Task2");
            latch2.countDown();// Signal the task2 completion
        });

        es.submit(() -> {
            try {
                latch2.wait();// Waits for task2 completion
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Task3");
        });

        es.shutdown();
    }
}
