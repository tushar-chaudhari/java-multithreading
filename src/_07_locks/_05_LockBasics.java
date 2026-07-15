package _07_locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class _05_LockBasics {
    public static void main(String[] args) {
        //lockBasics();
        //lockInterruptibly();
        //tryLock();
        tryLockWithFairness();
    }

    private static void tryLockWithFairness() {
        Lock lock = new ReentrantLock(true);
        try{
            boolean lockSuccessful = lock.tryLock(1000, TimeUnit.MILLISECONDS);
            System.out.println(Thread.currentThread().getName() + " lock successful: " + lockSuccessful);
        }catch (InterruptedException e){
            e.printStackTrace();
        }finally {
            lock.unlock();
        }
    }

    private static void tryLock() {
        Lock lock = new ReentrantLock();
        try{
            boolean lockSuccessful = lock.tryLock();
            // if lock is available -> acquires it immediately
            // if lock is not available => return false
            // it does not wait, it's a non-blocking call
            // even if we pass true in ReentrantLock constructor to guarantee fairness, it's not guaranteed for tryLock
            System.out.println(Thread.currentThread().getName() + " lock successful: " + lockSuccessful);
        }finally {
            lock.unlock();
        }
    }

    private static void lockInterruptibly() {
        Lock lock = new ReentrantLock();
        // try below statement with and without commenting
        //Thread.currentThread().interrupt();
        try{
            lock.lockInterruptibly();
            // it checks where thread is interrupted or not, if it is interrupted then it throws InterruptedException.
            // if it's not interrupted then it gets the lock.
            System.out.println(Thread.currentThread().getName() + " Thread has acquired the lock.");
            lock.unlock();
        }catch (InterruptedException e){
            System.out.println("Thread Interrupted");
        }
    }

    private static void lockBasics() {
        Lock lock = new ReentrantLock(false);
        Runnable runnable = () -> {
            lockSleepUnlock(lock, 1000);
        };

        Thread thread1 = new Thread(runnable, "Thread-1");
        Thread thread2 = new Thread(runnable, "Thread-2");
        Thread thread3 = new Thread(runnable, "Thread-3");

        thread1.start();
        thread2.start();
        thread3.start();

    }

    private static void lockSleepUnlock(Lock lock, int milliseconds) {
        try{
            lock.lock();
            System.out.println(Thread.currentThread().getName() + " has acquired the lock.");
            try{
                Thread.sleep(milliseconds);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }finally {
            lock.unlock();
        }
    }
}
/*
Synchronized vs Locks
1. Synchronized blocks must be contained within a single method.
   lock.lock() and lock.unlock() can be called from different methods.

2. lock.lock() and lock.unlock() provides the same visibility and
   happens before guarantees as entering and exiting a synchronized block

3. Synchronized blocks are always reentrant. Lock could decide not to be.

4. Synchronized blocks do not guarantee fairness. Locks can.

 */