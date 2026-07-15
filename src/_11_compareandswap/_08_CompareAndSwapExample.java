package _11_compareandswap;

public class _08_CompareAndSwapExample {
    public static void main(String[] args) {

        _02_Counter counter = new _04_SimpleCounter(new _05_ProblematicLock());
        _03_CountRunnable runnable1 = new _03_CountRunnable(counter, 1_000_000);
        _03_CountRunnable runnable2 = new _03_CountRunnable(counter, 1_000_000);

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);

        thread1.start();
        thread2.start();
    }
}
/*
op:

When _05_ProblematicLock used:
Counter value: 1502655
Counter value: 1998487

when _06_CompareAndSwapLock used:
Counter value: 1904609
Counter value: 2000000
 */
