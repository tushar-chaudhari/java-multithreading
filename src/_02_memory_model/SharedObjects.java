package _02_memory_model;

public class SharedObjects {
    public static void main(String[] args) {
        Runnable runnable = new MyRunnable();

        Thread thread1 = new Thread(runnable, "My Thread 1");
        Thread thread2 = new Thread(runnable, "My Thread 2");

        thread1.start();
        thread2.start();
    }
}
/*
My Thread 1 :  156759
My Thread 2 :  200000
 */