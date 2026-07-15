package _09_Deadlock._02_DeadlockDetection;

import _09_Deadlock._01_DeadlockExamples._01A_RunnableLock1;
import _09_Deadlock._01_DeadlockExamples._01B_RunnableLock2;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class _01_LockReordering {
    public static void main(String[] args) {
        Lock lock1 = new ReentrantLock();
        Lock lock2 = new ReentrantLock();

        Runnable runnable1 = new _01A_LockReorderingRunnable1(lock1, lock2);
        Runnable runnable2 = new _01B_LockReorderingRunnable2(lock1, lock2);

        Thread thread1 = new Thread(runnable1, "Thread-1");
        Thread thread2 = new Thread(runnable2, "Thread-2");;

        thread1.start();
        thread2.start();
    }
}
/*
In both threads order is consistent
lock1 and then lock2
 */