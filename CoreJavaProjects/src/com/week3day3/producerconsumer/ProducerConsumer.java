package com.week3day3.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity;

    public ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void produce(int value) throws InterruptedException {
        while (buffer.size() == capacity) {
            System.out.println("Buffer is full. Producer is waiting...");
            wait();
        }

        buffer.add(value);
        System.out.println("Produced: " + value);

        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (buffer.isEmpty()) {
            System.out.println("Buffer is empty. Consumer is waiting...");
            wait();
        }

        int value = buffer.remove();
        System.out.println("Consumed: " + value);

        notifyAll();
        return value;
    }

    public static void main(String[] args) {
        ProducerConsumer producerConsumer = new ProducerConsumer(5);

        Thread producer = new Thread(
                new ProducerThread(producerConsumer),
                "Producer");

        Thread consumer = new Thread(
                new ConsumerThread(producerConsumer),
                "Consumer");

        producer.start();
        consumer.start();
    }
}
