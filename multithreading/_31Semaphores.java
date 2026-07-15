package multithreading;

import java.util.concurrent.Semaphore;

public class _31Semaphores {
    
    // Binary Semaphore (Mutex) Example
    static class BinarySemaphoreExample {
        private int counter = 0;
        private Semaphore mutex = new Semaphore(1); // Only 1 permit
        
        public void increment() {
            try {
                mutex.acquire(); // Lock
                counter++;
                System.out.println(Thread.currentThread().getName() + " incremented: " + counter);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                mutex.release(); // Unlock
            }
        }
        
        public int getCounter() {
            return counter;
        }
    }
    
    // Counting Semaphore Example
    static class CountingSemaphoreExample {
        private Semaphore semaphore = new Semaphore(3); // 3 permits (e.g., 3 parking spots)
        
        public void accessResource(String vehicleName) {
            try {
                System.out.println(vehicleName + " is waiting for a spot...");
                semaphore.acquire(); // Decrement permit
                System.out.println(vehicleName + " parked! Available spots: " + semaphore.availablePermits());
                Thread.sleep(2000); // Simulate parking time
                System.out.println(vehicleName + " left the parking lot");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                semaphore.release(); // Increment permit
                System.out.println("Available spots: " + semaphore.availablePermits());
            }
        }
    }
    
    public static void main(String[] args) {
        // Binary Semaphore Demo
        System.out.println("=== Binary Semaphore (Mutex) Demo ===");
        BinarySemaphoreExample bse = new BinarySemaphoreExample();
        
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 3; j++) {
                    bse.increment();
                }
            });
            threads[i].start();
        }
        
        // Wait for all threads to complete
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Final Counter: " + bse.getCounter());
        // Counting Semaphore Demo
        System.out.println("\n=== Counting Semaphore Demo ===");
        CountingSemaphoreExample cse = new CountingSemaphoreExample();
        
        for (int i = 1; i <= 5; i++) {
            new Thread(() -> cse.accessResource("Car-" + Thread.currentThread().getName()), Integer.toString(i)).start();
        }
    }
}
/*
1. what happens if thread calls release() without acquiring the semaphore first?
- If a thread calls release() without acquiring the semaphore first, it will increase the semaphore's permit count, potentially allowing more threads to acquire the semaphore than intended. This can lead to resource contention and unexpected behavior in the application.
2. How would you implement a barrier synchronisation pattern using semaphores?
- A barrier synchronization pattern can be implemented using semaphores by creating a semaphore with a permit count equal to the number of threads that need to wait at the barrier. Each thread would call acquire() on the semaphore when it reaches the barrier, and once all threads have called acquire(), they can proceed. To release the threads, you can call release() on the semaphore the same number of times as the number of threads waiting at the barrier.
*/