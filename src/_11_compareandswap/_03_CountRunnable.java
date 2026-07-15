package _11_compareandswap;

public class _03_CountRunnable implements Runnable {
    private _02_Counter counter = null;
    private long iterations = 0;

    public _03_CountRunnable(_02_Counter counter, long iterations){
        this.counter = counter;
        this.iterations = iterations;
    }

    @Override
    public void run() {
        for (int i = 0; i < iterations; i++) {
            counter.inc();
        }
        System.out.println("Counter value: " + counter.getCount());
    }
}
