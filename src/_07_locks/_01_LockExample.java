package _07_locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class _01_LockExample {
    public static void main(String[] args) {
        // lock without fairness => starvation can occur
        Lock lock = new ReentrantLock();

        lock.lock();

        // do something

        lock.unlock();

        Lock lockWithFairness = new ReentrantLock(true);

        lockWithFairness.lock();
        // do something
        lockWithFairness.unlock();
        // the lock locking order will be honored instead of how threads gets access to lock the lock.
        // fairness comes with performance overhead
    }
}
/*
To Guarantee fairness between threads for accessing lock we just need to pass true in ReentrantLock constructor
 */
