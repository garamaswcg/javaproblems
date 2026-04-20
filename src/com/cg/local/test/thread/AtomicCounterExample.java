package com.cg.local.test.thread;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounterExample {
    public static void main(String[] args) throws InterruptedException {
        // 1. Initialize with 0
        AtomicInteger counter = new AtomicInteger(0);

        // Define a task that increments the counter 1000 times
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.incrementAndGet(); // Atomically: ++value
            }
        };

        // Create and start two threads
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start();
        t2.start();

        // Wait for both to finish
        t1.join();
        t2.join();

        // Should consistently print 2000
        System.out.println("Final count: " + counter.get());
    }
}
