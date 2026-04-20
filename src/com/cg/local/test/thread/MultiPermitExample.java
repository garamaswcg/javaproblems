package com.cg.local.test.thread;

import java.util.concurrent.Semaphore;

public class MultiPermitExample {
    // Semaphore initialized with 5 permits
    private static final Semaphore semaphore = new Semaphore(5);

    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker needs 3 permits...");

                // Acquiring 3 permits at once
                semaphore.acquire(3);

                System.out.println("Worker acquired 3 permits. Remaining: " + semaphore.availablePermits());

                // Simulate work
                Thread.sleep(2000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                // Must release the same number of permits acquired
                System.out.println("Worker releasing 3 permits...");
                semaphore.release(3);
                System.out.println("Final permits available: " + semaphore.availablePermits());
            }
        });

        worker.start();
    }
}
