package _09_Deadlock._02_DeadlockDetection;

import java.util.concurrent.locks.Lock;

public class _01A_LockReorderingRunnable1 implements Runnable{
    Lock lock1 = null;
    Lock lock2 = null;
    public _01A_LockReorderingRunnable1(Lock lock1, Lock lock2){
        this.lock1 = lock1;
        this.lock2 = lock2;
    }
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + ": Attempting to lock lock 1");
        lock1.lock();
        System.out.println(threadName + ": Lock 1 is acquired");
        try{
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println(threadName + ": Attempting to lock lock 2");
        lock2.lock();
        System.out.println(threadName + ": Lock 2 is acquired");

        lock1.unlock();
        lock2.unlock();
    }
}
