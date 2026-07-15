package _11_compareandswap;

import java.util.concurrent.atomic.AtomicLong;

public class _07_OptimisticLockCounter implements _02_Counter {
    private AtomicLong count = new AtomicLong();
    @Override
    public void inc() {
        boolean incSuccessful = false;
        while(!incSuccessful) {
            long value = this.count.get();
            long newValue = value + 1;
            //all treads will read initial value and update.
            //but only one tread will do compareAndSet() operation.
            incSuccessful = this.count.compareAndSet(value, newValue);
        }
    }

    @Override
    public long getCount() {
        return this.count.get();
    }
}
