package _01basics;

public class ThreadExample5 {
    public static void main(String[] args) {
        System.out.println("Main Thread Started");
        Runnable runnable = () -> {
            System.out.println("Lambda Runnable is running.");
            System.out.println("Lambda Runnable finished.");
        };
        Thread thread = new Thread(runnable);
        thread.start();
        System.out.println("Main Thread finished");
    }
}