package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class _32BarrierSynchronisation {
    Semaphore mutex = new Semaphore(1);
    Semaphore barrier = new Semaphore(0);
    int count;
    int parties;
    public void await(int currentThread){
        try {
            mutex.acquire();
            count --;
            if(count == 0){
                System.out.println("Thread - " + currentThread + " is the last to arrive at the barrier. Releasing all threads.");
                barrier.release(parties - 1); // Release all waiting threads
                count = parties; // Reset count for next use
                mutex.release(); // Allow other threads to proceed
            }else{
                mutex.release(); // Allow other threads to update count
                barrier.acquire(); // Wait until all threads reach the barrier
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void main(String[] args) {
        _32BarrierSynchronisation barrierSync = new _32BarrierSynchronisation();
        int numThreads = 5;
        barrierSync.parties = numThreads;
        barrierSync.count = numThreads;

       ExecutorService executor = Executors.newFixedThreadPool(numThreads);
         for(int i = 0; i < numThreads; i++){
              final int threadId = i + 1;
              executor.submit(() -> {
                System.out.println("Thread " + threadId + " is performing its task in Phase 1.");
                try {
                     Thread.sleep(1000); // Simulate work
                } catch (InterruptedException e) {
                     Thread.currentThread().interrupt();
                }
                System.out.println("Thread " + threadId + " is waiting at the barrier for phase 1.");
                barrierSync.await(threadId);
                System.out.println("Thread " + threadId + " has passed the barrier from phase 1.");

                System.out.println("Thread " + threadId + " is performing its task in Phase 2.");
                try {
                     Thread.sleep(1000); // Simulate work
                } catch (InterruptedException e) {
                     Thread.currentThread().interrupt();
                }
                System.out.println("Thread " + threadId + " is waiting at the barrier for phase 2.");
                barrierSync.await(threadId);
                System.out.println("Thread " + threadId + " has passed the barrier from phase 2.");
            });
         }
        executor.shutdown();
    }
}
