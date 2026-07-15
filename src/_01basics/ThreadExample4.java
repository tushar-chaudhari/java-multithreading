package _01basics;

public class ThreadExample4 {
    public static void main(String[] args) {
        System.out.println("Main Thread Started");
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous Runnable is running.");
                System.out.println("Anonymous Runnable finished.");
            }
        };
        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Main Thread finished");
    }
}