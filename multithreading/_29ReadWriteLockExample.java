package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class _29ReadWriteLockExample {
    
    static class SharedResource {
        private int data = 0;
        private final ReadWriteLock lock = new ReentrantReadWriteLock();
        
        // Reader method - multiple threads can execute simultaneously
        public void read() {
            String threadName = Thread.currentThread().getName();
            lock.readLock().lock();
            try {
                System.out.println(threadName + " ACQUIRED READ lock, reading data: " + data);
                Thread.sleep(2000); // Simulate read operation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                System.out.println(threadName + " RELEASING READ lock");
                lock.readLock().unlock();
            }
        }
        
        // Writer method - only ONE thread can execute at a time
        public void write(int value) {
            String threadName = Thread.currentThread().getName();
            lock.writeLock().lock();
            try {
                System.out.println(threadName + " ACQUIRED WRITE lock, writing data: " + value);
                data = value;
                Thread.sleep(2000); // Simulate write operation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                System.out.println(threadName + " RELEASING READ lock");
                lock.writeLock().unlock();
            }
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        // Submit 3 reader threads
        executor.submit(() -> resource.read());   // Reader 1
        executor.submit(() -> resource.read());   // Reader 2
        executor.submit(() -> resource.read());   // Reader 3
        
        // Submit 2 writer threads
        executor.submit(() -> resource.write(10)); // Writer 1
        executor.submit(() -> resource.write(20)); // Writer 2

        // simulate reader threads again
        executor.submit(() -> resource.read());   // Reader 1
        executor.submit(() -> resource.read());   // Reader 2 
        
        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);
    }
}
/*

Timeline:

Reader 1:  ████ (reads data=0)
Reader 2:  ████ (reads data=0)
Reader 3:  ████ (reads data=0)
           ↓
Writer 1:        ████ (writes data=10, all readers must finish first)
           ↓
Reader 4:             ████ (reads data=10 - UPDATED value)
Reader 5:             ████ (reads data=10 - SAME value)
           ↓
Writer 2:                  ████ (writes data=20, all readers must finish)
           ↓
Reader 6:                       ████ (reads data=20 - LATEST value)

Key Guarantees
Scenario	What Happens
Multiple readers	All read the same current value ✅
Writer arrives	Waits for all readers to finish, then writes
New readers arrive during write	Wait for writer to finish
New writer arrives	Waits for all previous writers

*/