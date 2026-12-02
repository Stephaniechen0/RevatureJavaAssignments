package com.week3day3.producerconsumer;

public class ConsumerThread implements Runnable {

    private final ProducerConsumer producerConsumer;

    public ConsumerThread(ProducerConsumer producerConsumer) {
        this.producerConsumer = producerConsumer;
    }

    @Override
    public void run() {
        try {
            // Consume exactly ten values.
            for (int count = 1; count <= 10; count++) {
                producerConsumer.consume();

                // Pause briefly to make each turn visible.
                Thread.sleep(700);
            }
        } catch (InterruptedException exception) {
            // Restore interruption status after an interruption.
            Thread.currentThread().interrupt();
            System.out.println("Consumer thread was interrupted.");
        }

        System.out.println("Consumer finished.");
    }
}
