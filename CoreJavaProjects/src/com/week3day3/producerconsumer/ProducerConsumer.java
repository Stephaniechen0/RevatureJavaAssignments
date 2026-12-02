package com.week3day3.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity;
    private boolean producerTurn = true;

    public ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    // Adds a value when it is the producer's turn and the buffer is not full.
    public synchronized void produce(int value) throws InterruptedException {
        while (!producerTurn || buffer.size() == capacity) {
            wait();
        }

        buffer.add(value);
        System.out.println("Produced: " + value);

        // Let the consumer take the next turn.
        producerTurn = false;
        notifyAll();
    }

    // Removes a value when it is the consumer's turn and the buffer is not empty.
    public synchronized int consume() throws InterruptedException {
        while (producerTurn || buffer.isEmpty()) {
            wait();
        }

        int value = buffer.remove();
        System.out.println("Consumed: " + value);

        // Let the producer take the next turn.
        producerTurn = true;
        notifyAll();

        return value;
    }

    public static void main(String[] args) {
        ProducerConsumer producerConsumer = new ProducerConsumer(5);

        // Lambda expressions implement the Runnable functional interface.
        Thread producer = new Thread(
                () -> new ProducerThread(producerConsumer).run(),
                "Producer");

        Thread consumer = new Thread(
                () -> new ConsumerThread(producerConsumer).run(),
                "Consumer");

        producer.start();
        consumer.start();
    }
}
