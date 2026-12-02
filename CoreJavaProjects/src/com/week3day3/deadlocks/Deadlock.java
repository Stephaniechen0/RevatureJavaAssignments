package com.week3day3.deadlocks;

public class Deadlock {
    public static void main(String[] args) {
        Object resourceA = new Object();
        Object resourceB = new Object();

        Thread producer = new ProducerThread(resourceA, resourceB);
        Thread consumer = new ConsumerThread(resourceA, resourceB);

        producer.start();
        consumer.start();
    }
}
