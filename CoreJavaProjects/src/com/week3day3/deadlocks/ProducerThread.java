package com.week3day3.deadlocks;

public class ProducerThread extends Thread {
    private final Object resourceA;
    private final Object resourceB;

    public ProducerThread(Object resourceA, Object resourceB) {
        super("Producer");
        this.resourceA = resourceA;
        this.resourceB = resourceB;
    }

    @Override
    public void run() {
        System.out.println("Producer: waiting to lock Resource A");

        // Acquire the first lock: Resource A.
        synchronized (resourceA) {
            System.out.println("Producer: locked Resource A");

            try {
                // Delay makes it possible for the Consumer thread
                // to acquire Resource B before this thread continues.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // Restore the thread's interrupted status.
                Thread.currentThread().interrupt();
            }

            System.out.println("Producer: waiting to lock Resource B");

            // Attempt to acquire Resource B while still holding Resource A.
            synchronized (resourceB) {
                System.out.println("Producer: locked Resource B");
                System.out.println("Producer: produced data");
            }
        }
    }
}