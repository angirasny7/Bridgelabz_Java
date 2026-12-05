
package Multithreading;

import java.util.Scanner;

/*
 * Problem Statement 1: Simple Threaded Counter
 * Create multiple threads to count from 1 to a given limit.
 * Each thread handles a portion of the range, using synchronization
 * to maintain the correct counting order.
 */

class Counter {

    private int currentNumber = 1;
    private final int limit;

    public Counter(int limit) {
        this.limit = limit;
    }

    // Synchronized method ensures only one thread prints at a time
    public synchronized void printNumbers(int start, int end) {

        while (currentNumber <= end && currentNumber <= limit) {

            // Wait until this thread's assigned range is reached
            while (currentNumber < start && currentNumber <= limit) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            // Print numbers belonging to this thread's range
            while (currentNumber >= start &&
                    currentNumber <= end &&
                    currentNumber <= limit) {

                System.out.println(
                        Thread.currentThread().getName()
                                + " : " + currentNumber
                );

                currentNumber++;
            }

            // Notify other threads after completing this range
            notifyAll();
        }
    }
}

class CountingThread extends Thread {

    private final Counter counter;
    private final int start;
    private final int end;

    public CountingThread(Counter counter, int start, int end) {
        this.counter = counter;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        counter.printNumbers(start, end);
    }
}

public class SimpleThreadedCounter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter the counting limit: ");
            int limit = scanner.nextInt();

            if (limit <= 0) {
                System.out.println("Please enter a positive integer.");
                return;
            }

            // Divide the counting range among three threads
            int numberOfThreads = 3;
            int rangeSize = (int) Math.ceil((double) limit / numberOfThreads);

            Counter counter = new Counter(limit);

            CountingThread[] threads = new CountingThread[numberOfThreads];

            for (int i = 0; i < numberOfThreads; i++) {

                int start = i * rangeSize + 1;
                int end = Math.min((i + 1) * rangeSize, limit);

                threads[i] = new CountingThread(counter, start, end);
                threads[i].setName("Thread-" + (i + 1));
            }

            // Start all threads
            for (CountingThread thread : threads) {
                thread.start();
            }

            // Wait for all threads to finish
            for (CountingThread thread : threads) {
                thread.join();
            }

            System.out.println("Counting completed successfully.");

        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter an integer.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        } finally {
            scanner.close();
        }
    }
}
