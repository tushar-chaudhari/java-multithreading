package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
public class _33ReadWriteLockLimitedReadersSemaphore {

    private final Semaphore mutex = new Semaphore(1); // For mutual exclusion
    private final Semaphore writeLock = new Semaphore(1); // To control access for writers
    private final Semaphore readLock = new Semaphore(1); // To control access for readers
    private int readerCount = 0; // Number of active readers
    private final int maxReaders; // Max number of concurrent readers
    private final Semaphore readerLimit; // Semaphore to limit concurrent readers
    
    // Constructor to set maxReaders
    public _33ReadWriteLockLimitedReadersSemaphore(int maxReaders) {
        this.maxReaders = maxReaders;
        this.readerLimit = new Semaphore(maxReaders);
    }
    
    // Default constructor
    public _33ReadWriteLockLimitedReadersSemaphore() {
        this(4); // Default to 4 concurrent readers
    }
    
    public void lockRead() throws InterruptedException {
        readerLimit.acquire(); // Limit concurrent readers
        readLock.acquire(); // Block if writers are waiting
        mutex.acquire();
        readerCount++;
        if (readerCount == 1) {
            writeLock.acquire(); // First reader blocks writers
        }
        mutex.release();
        readLock.release(); // Allow next reader to proceed
    }
    
    public void unlockRead() {
        try {
            mutex.acquire();
            readerCount--;
            if (readerCount == 0) {
                writeLock.release(); // Last reader allows writers
            }
            mutex.release();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while unlocking", e);
        } finally {
            readerLimit.release(); // Always release the reader limit
        }
    }
    
    public void lockWrite() throws InterruptedException {
        readLock.acquire(); // Block new readers
        writeLock.acquire(); // Wait for readers to finish & block other writers
    }
    
    public void unlockWrite() {
        writeLock.release(); // Allow other writers
        readLock.release(); // Allow readers
    }
    
    public static void main(String[] args) throws InterruptedException {
        _33ReadWriteLockLimitedReadersSemaphore example = new _33ReadWriteLockLimitedReadersSemaphore(4);
        ExecutorService executor = Executors.newFixedThreadPool(20);
        
        System.out.println("=== Scenario: LIMITED to " + example.maxReaders + " Concurrent Readers ===\n");
        
        // Batch 1: Readers 1-3
        for (int i = 0; i < 3; i++) {
            final int readerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockRead();
                    System.out.println("Reader " + readerId + " is reading.");
                    Thread.sleep(1500);
                    System.out.println("Reader " + readerId + " finished reading.");
                    example.unlockRead();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Reader " + readerId + " was interrupted.");
                }
            });
        }
        
        // Batch 2: Writers 1-2
        for (int i = 0; i < 2; i++) {
            final int writerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockWrite();
                    System.out.println("Writer " + writerId + " is writing.");
                    Thread.sleep(2000);
                    System.out.println("Writer " + writerId + " finished writing.");
                    example.unlockWrite();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Writer " + writerId + " was interrupted.");
                }
            });
        }
        
        // Batch 3: Readers 4-6
        for (int i = 3; i < 6; i++) {
            final int readerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockRead();
                    System.out.println("Reader " + readerId + " is reading.");
                    Thread.sleep(1500);
                    System.out.println("Reader " + readerId + " finished reading.");
                    example.unlockRead();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Reader " + readerId + " was interrupted.");
                }
            });
        }
        
        // Batch 4: Writers 3-4
        for (int i = 2; i < 4; i++) {
            final int writerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockWrite();
                    System.out.println("Writer " + writerId + " is writing.");
                    Thread.sleep(2000);
                    System.out.println("Writer " + writerId + " finished writing.");
                    example.unlockWrite();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Writer " + writerId + " was interrupted.");
                }
            });
        }
        
        // Batch 5: Readers 7-9
        for (int i = 6; i < 9; i++) {
            final int readerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockRead();
                    System.out.println("Reader " + readerId + " is reading.");
                    Thread.sleep(1500);
                    System.out.println("Reader " + readerId + " finished reading.");
                    example.unlockRead();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Reader " + readerId + " was interrupted.");
                }
            });
        }
        
        // Batch 6: Writers 5-6
        for (int i = 4; i < 6; i++) {
            final int writerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockWrite();
                    System.out.println("Writer " + writerId + " is writing.");
                    Thread.sleep(2000);
                    System.out.println("Writer " + writerId + " finished writing.");
                    example.unlockWrite();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Writer " + writerId + " was interrupted.");
                }
            });
        }
        
        // Batch 7: Readers 10-12
        for (int i = 9; i < 12; i++) {
            final int readerId = i + 1;
            executor.submit(() -> {
                try {
                    example.lockRead();
                    System.out.println("Reader " + readerId + " is reading.");
                    Thread.sleep(1500);
                    System.out.println("Reader " + readerId + " finished reading.");
                    example.unlockRead();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Reader " + readerId + " was interrupted.");
                }
            });
        }
        
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println("\n=== All tasks completed ===");
    }
}