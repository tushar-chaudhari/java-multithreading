package _05_raceCondition;

public class _01_Counter {
    private long counter = 0;

    public long incAndGet(){
        counter ++;
        return this.counter;
    }
    public long get(){
        return this.counter;
    }
}
