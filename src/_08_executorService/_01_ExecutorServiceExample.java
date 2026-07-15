package _08_executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _01_ExecutorServiceExample {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        executorService.execute(getRunnable("Task-1"));
        executorService.execute(getRunnable("Task-2"));
        executorService.execute(getRunnable("Task-3"));

        executorService.shutdown();
    }

    private static Runnable getRunnable(String msg) {
        return () ->{
            String printMsg = Thread.currentThread().getName() + ":" + msg;
            System.out.println(printMsg);
        };
    }
}
