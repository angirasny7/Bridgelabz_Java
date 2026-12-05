
package Multithreading;

import java.util.ArrayDeque;
import java.util.Queue;

/*
 * Problem Statement 2: Producer-Consumer with Shared Resource
 * Create producer and consumer threads that communicate through
 * a shared queue using synchronization, wait() and notifyAll().
 */

public class ProducerConsumer {

    // Shared resource used by producer and consumer
    static class SharedQueue {

        private final Queue<Integer> queue = new ArrayDeque<>();
        private final int capacity = 3;
        private boolean productionCompleted = false;

        // Add tasks to the shared queue
        public synchronized void produce(int task) throws InterruptedException {

            // Wait if the queue is full
            while (queue.size() == capacity) {
                wait();
            }

            queue.add(task);

            System.out.println("Produced Task: " + task);

            // Notify the consumer that a task is available
            notifyAll();
        }

        // Retrieve tasks from the shared queue
        public synchronized Integer consume() throws InterruptedException {

            // Wait while the queue is empty and production is ongoing
            while (queue.isEmpty() && !productionCompleted) {
                wait();
            }

            // Stop consuming when all tasks are processed
            if (queue.isEmpty() && productionCompleted) {
                return null;
            }

            int task = queue.poll();

            System.out.println("Consumed Task: " + task);

            // Notify the producer that space is available
            notifyAll();

            return task;
        }

        // Mark production as completed
        public synchronized void finishProduction() {
            productionCompleted = true;
            notifyAll();
        }
    }

    // Producer thread generates tasks
    static class Producer extends Thread {

        private final SharedQueue sharedQueue;

        public Producer(SharedQueue sharedQueue) {
            this.sharedQueue = sharedQueue;
        }

        @Override
        public void run() {

            try {
                for (int i = 1; i <= 10; i++) {
                    sharedQueue.produce(i);
                    Thread.sleep(300);
                }

                System.out.println("Producer completed all tasks.");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer thread interrupted.");

            } finally {
                sharedQueue.finishProduction();
            }
        }
    }

    // Consumer thread processes tasks
    static class Consumer extends Thread {

        private final SharedQueue sharedQueue;

        public Consumer(SharedQueue sharedQueue) {
            this.sharedQueue = sharedQueue;
        }

        @Override
        public void run() {

            try {
                while (true) {

                    Integer task = sharedQueue.consume();

                    if (task == null) {
                        break;
                    }

                    Thread.sleep(500);
                }

                System.out.println("Consumer completed all tasks.");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer thread interrupted.");
            }
        }
    }

    public static void main(String[] args) {

        SharedQueue sharedQueue = new SharedQueue();

        Producer producer = new Producer(sharedQueue);
        Consumer consumer = new Consumer(sharedQueue);

        // Start producer and consumer threads
        producer.start();
        consumer.start();

        try {
            // Wait for both threads to finish
            producer.join();
            consumer.join();

            System.out.println("Producer-Consumer execution completed.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }
    }
}
