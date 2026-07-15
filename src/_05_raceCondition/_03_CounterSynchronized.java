package _05_raceCondition;

public class _03_CounterSynchronized {
    private long counter = 0;

    public long incAndGet(){
        synchronized(this){
            counter ++;
            return this.counter;
        }
    }
    public long get(){
        synchronized (this){
            return this.counter;
        }
    }
}
