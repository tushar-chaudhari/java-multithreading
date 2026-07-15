package multithreading;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class _30ReentrantTryLockExample {
    ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {
        _30ReentrantTryLockExample example = new _30ReentrantTryLockExample();

        // Start a thread that performs a long task
        new Thread(() -> example.longTask("Long Task 1")).start();

        try {
            // Ensure the long task starts before the short tasks
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Start another thread that tries to perform a short task
        new Thread(() -> example.tryShortTask("Short Task 1")).start();
        try {
            // Ensure the long task starts before the short tasks
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Start another thread that tries to perform a short task
        new Thread(() -> example.tryShortTask("Short Task 2")).start();
    }
    public void longTask(String task){
        lock.lock();
        try {
            System.out.println("Thread " + Thread.currentThread().getName() + " started task: " + task);
            Thread.sleep(3000); // Simulate long-running task
            System.out.println("Thread " + Thread.currentThread().getName() + " completed task: " + task);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public void tryShortTask(String task){
        try {
            if(lock.tryLock(2, TimeUnit.SECONDS)){
                try {
                    System.out.println("Thread " + Thread.currentThread().getName() + " started short task: " + task);
                    Thread.sleep(1000); // Simulate short task
                    System.out.println("Thread " + Thread.currentThread().getName() + " completed short task: " + task);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println("Thread " + Thread.currentThread().getName() + " could not acquire lock for short task: " + task);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread " + Thread.currentThread().getName() + " was interrupted while trying to acquire lock for short task: " + task);
            e.printStackTrace();
        }
    }
}
