package _02_memory_model;

public class MyRunnable implements Runnable{
    private int count = 0;
    @Override
    public void run() {
        for(int i = 0; i < 1_00_000; i ++) {
            synchronized (this) {
                this.count++;
            }
        }
        System.out.println(Thread.currentThread().getName() + " :  " + count);
    }
}
/*
If we don't make it synchronized then writes visibility problem will occur and we won't get 2million count.
 */