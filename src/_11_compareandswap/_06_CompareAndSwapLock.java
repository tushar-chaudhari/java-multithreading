package _11_compareandswap;

import java.util.concurrent.atomic.AtomicBoolean;

public class _06_CompareAndSwapLock implements _01_MyLock {

    private AtomicBoolean atomicLocked = new AtomicBoolean(false);
    @Override
    public void lock() {
        while(!atomicLocked.compareAndSet(false, true)){
            // busy wait - until compareAndSet() succeeds.
        }
        // atomicLocked.set(true); - as we have used compareAndSet
    }

    @Override
    public void unlock() {
        this.atomicLocked.set(false);
    }
}
/*
compareAndSet() is an atomic operation.
That means the comparison and update happen as one indivisible operation.

These two steps are not separated like this:
if (atomicLocked.get() == false) {
    atomicLocked.set(true);
}
That code above would not be safe, because multiple threads could see false at the same time.
But CAS does this as one atomic hardware-level operation.
 */