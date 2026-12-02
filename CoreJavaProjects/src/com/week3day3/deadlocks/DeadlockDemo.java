package com.week3day3.deadlocks;

public class DeadlockDemo {

    public static void main(String[] args) {
        Object resourceA = new Object();
        Object resourceB = new Object();

        // Lambdas provide Runnable implementations for both threads.
        Runnable producer = () -> produce(resourceA, resourceB);
        Runnable consumer = () -> consume(resourceA, resourceB);

        Thread producerThread = new Thread(producer, "Producer");
        Thread consumerThread = new Thread(consumer, "Consumer");

        producerThread.start();
        consumerThread.start();
    }

    private static void produce(Object resourceA, Object resourceB) {
        System.out.println("Producer: waiting to lock Resource A");

        // This thread acquires Resource A, then attempts Resource B.
        synchronized (resourceA) {
            System.out.println("Producer: locked Resource A");
            sleep(100);

            System.out.println("Producer: waiting to lock Resource B");

            synchronized (resourceB) {
                System.out.println("Producer: locked Resource B");
                System.out.println("Producer: produced data");
            }
        }
    }

    private static void consume(Object resourceA, Object resourceB) {
        System.out.println("Consumer: waiting to lock Resource B");

        // This thread acquires Resource B, then attempts Resource A.
        synchronized (resourceB) {
            System.out.println("Consumer: locked Resource B");
            sleep(100);

            System.out.println("Consumer: waiting to lock Resource A");

            synchronized (resourceA) {
                System.out.println("Consumer: locked Resource A");
                System.out.println("Consumer: consumed data");
            }
        }
    }

    private static void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException exception) {
            // Preserve interruption status instead of silently stopping.
            Thread.currentThread().interrupt();
        }
    }
}
