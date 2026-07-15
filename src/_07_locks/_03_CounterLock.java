package _07_locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class _03_CounterLock {
    private long count = 0;
    private Lock lock = new ReentrantLock();
    public void inc(){
        try{
            lock.lock();
            this.count ++;
        }finally {
            lock.unlock();
        }
    }

    public long get(){
        try{
            lock.lock();
            return this.count;
        }finally {
            lock.unlock();
        }
    }
}
