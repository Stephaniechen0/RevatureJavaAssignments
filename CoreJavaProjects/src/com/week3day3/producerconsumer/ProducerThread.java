package com.week3day3.producerconsumer;

public class ProducerThread implements Runnable {

    private final ProducerConsumer producerConsumer;

    public ProducerThread(ProducerConsumer producerConsumer) {
        this.producerConsumer = producerConsumer;
    }

    @Override
    public void run() {
        int value = 1;

        try {
            while (value <= 10) {
                producerConsumer.produce(value);

                Thread.sleep(500);
                value++;
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Producer thread was interrupted.");
        }

        System.out.println("Producer finished.");
    }
}
