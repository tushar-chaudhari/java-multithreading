package _02_memory_model;

public class SeparateObjects {
    public static void main(String[] args) {
        Runnable myRunnable1 = new MyRunnable();
        Runnable myRunnable2 = new MyRunnable();

        Thread thread1 = new Thread(myRunnable1, "Thread 1");
        Thread thread2 = new Thread(myRunnable2, "Thread 2");

        thread1.start();
        thread2.start();
    }
}
/*
op:
Thread 2 :  100000
Thread 1 :  100000
 */