package _07_locks;

public class _02_CounterSynchronized {
    private long count = 0;

    public synchronized void inc(){
        this.count ++;
    }

    public synchronized long getCount(){
        return this.count;
    }
}
