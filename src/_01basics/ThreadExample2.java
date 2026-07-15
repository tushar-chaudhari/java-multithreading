package _01basics;

public class ThreadExample2 {
    public static class MyThread extends Thread{
        @Override
        public void run(){
            System.out.println("MyThread is running.");
            System.out.println("MyThread finished.");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main thread started.");
        MyThread thread = new MyThread();
        thread.setDaemon(true);
        thread.start();
        System.out.println("Main thread finished.");
    }
}
