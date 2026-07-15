package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class _33ReadLockUsingSemaphores {
    Semaphore mutex = new Semaphore(1); // For mutual exclusion
    Semaphore writeLock = new Semaphore(1); // To control access for writers
    int readerCount = 0; // Number of active readers
    public void lockRead() throws InterruptedException{
        mutex.acquire();
        readerCount++;
        if(readerCount == 1){
            // First reader locks the resource for writing
            // (e.g., by acquiring a write lock or setting a flag)
            writeLock.acquire(); // Block writers
        }
        mutex.release();
    }
    public void unlockRead() throws InterruptedException{
        mutex.acquire();
        readerCount--;
        if(readerCount == 0){
            // Last reader releases the write lock, allowing writers to proceed
            writeLock.release(); // Allow writers
        }
        mutex.release();
    }
    public void lockWrite() throws InterruptedException{
        writeLock.acquire(); // Writers acquire the write lock directly
    }
    public void unlockWrite(){
        writeLock.release(); // Writers release the write lock
    }
     public static void main(String[] args) {
         _33ReadLockUsingSemaphores example = new _33ReadLockUsingSemaphores();
         // You can create reader and writer threads here to test the implementation
         ExecutorService executor = Executors.newFixedThreadPool(5);
         for(int i = 0; i < 4; i ++){
                final int readerId = i + 1;
                executor.submit(() -> {
                    try {
                        example.lockRead();
                        System.out.println("Reader " + readerId + " is reading.");
                        Thread.sleep(1000); // Simulate reading time
                        System.out.println("Reader " + readerId + " finished reading.");
                        example.unlockRead();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
         }
         executor.submit(() -> {
                try {
                    example.lockWrite();
                    System.out.println("Writer is writing.");
                    Thread.sleep(2000); // Simulate writing time
                    System.out.println("Writer finished writing.");
                    example.unlockWrite();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
         });
         executor.shutdown();
     }
}
