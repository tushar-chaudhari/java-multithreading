package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class _28ReentrantLock {
    ReentrantLock lock = new ReentrantLock();
    int count = 0;

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        _28ReentrantLock example = new _28ReentrantLock();
        for(int i = 0; i < 5; i++){
            executorService.submit(() -> {
                example.incrementCount();
                System.out.println("\n\n");
            });
        }
        executorService.shutdown();
    }
    public void incrementCount(){
        lock.lock(); // Acquire the lock
        System.out.println("Thread " + Thread.currentThread().getName() + " acquired the lock.");
        try {
            // Critical section - only one thread can execute this at a time
            count++; // Increment the shared resource
            System.out.println("Thread " + Thread.currentThread().getName() + " is incrementing count to " + count);
            // Simulate some work with sleep
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Thread " + Thread.currentThread().getName() + " released the lock.");
            lock.unlock(); // Always release the lock in the finally block
            
        }
    }
}