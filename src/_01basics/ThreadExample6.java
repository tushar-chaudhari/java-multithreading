package _01basics;

public class ThreadExample6 {
    public static void main(String[] args) {
        Runnable runnable = () ->{
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " running");
        };

        Thread thread1 = new Thread(runnable, "The Thread 1");
        Thread thread2 = new Thread(runnable, "The Thread 2");

        thread1.start();
        thread2.start();
    }
}
