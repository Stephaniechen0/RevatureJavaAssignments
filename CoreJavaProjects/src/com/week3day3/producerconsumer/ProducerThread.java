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
            // Produce exactly ten values.
            while (value <= 10) {
                producerConsumer.produce(value);

                // Pause briefly so the turn-taking is visible.
                Thread.sleep(500);
                value++;
            }
        } catch (InterruptedException exception) {
            // Restore interruption status after an interruption.
            Thread.currentThread().interrupt();
            System.out.println("Producer thread was interrupted.");
        }

        System.out.println("Producer finished.");
    }
}
