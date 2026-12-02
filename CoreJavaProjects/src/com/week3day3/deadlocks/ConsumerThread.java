package com.week3day3.deadlocks;

public class ConsumerThread extends Thread {
    private final Object resourceA;
    private final Object resourceB;

    public ConsumerThread(Object resourceA, Object resourceB) {
        super("Consumer");
        this.resourceA = resourceA;
        this.resourceB = resourceB;
    }

    @Override
    public void run() {
        System.out.println("Consumer: waiting to lock Resource B");

        synchronized (resourceB) {
            System.out.println("Consumer: locked Resource B");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Consumer: waiting to lock Resource A");

            synchronized (resourceA) {
                System.out.println("Consumer: locked Resource A");
                System.out.println("Consumer: consumed data");
            }
        }
    }
}
