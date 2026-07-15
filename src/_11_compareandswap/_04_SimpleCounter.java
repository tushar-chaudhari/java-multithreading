package _11_compareandswap;

public class _04_SimpleCounter implements _02_Counter{

    private _01_MyLock lock = null;
    private long count = 0;

    public _04_SimpleCounter(_01_MyLock lock) {
        this.lock = lock;
    }

    @Override
    public void inc() {
        lock.lock();
        this.count ++;
        lock.unlock();
    }

    @Override
    public long getCount() {
        return this.count;
    }
}
