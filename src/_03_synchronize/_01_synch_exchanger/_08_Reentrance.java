package _03_synchronize._01_synch_exchanger;

public class _08_Reentrance {
    private int count = 0;

    public synchronized void inc(){
        this.count ++;
    }

    public synchronized int incrAndGet(){
        inc();
        return this.count;
    }
}
/*
A thread is allowed to enter another synchronized block from a synchronized block which holds same lock as of another synchronized block.
A thread that already holds a lock can acquire the same lock again when entering another synchronized block/method that requires that same lock. This is called reentrant locking or reentrant synchronization.
 */