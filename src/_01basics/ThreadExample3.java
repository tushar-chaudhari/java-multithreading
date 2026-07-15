package _01basics;

public class ThreadExample3 {
    public static class MyRunnable implements Runnable{
        @Override
        public void run() {
            System.out.println("MyRunnable is running.");
            System.out.println("MyRunnable finished.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main thread started.");
        Runnable runnable = new MyRunnable();
        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Main thread finished.");
    }
}
