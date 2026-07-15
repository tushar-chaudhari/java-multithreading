package _08_executorService;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class _04_ExecutorServiceExample4 {
    public static void main(String[] args) {
        ExecutorService executorService =
                Executors.newFixedThreadPool(1);

        Future future = executorService.submit(newRunnable("Task 1"));
        System.out.println(future.isDone());
        // as we are submitting runnable, the run method of runnable
        // returns void, so we can't get any object in future its void.

        try{
            future.get(); // blocking call, main thread will wait here
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(future.isDone());

        executorService.shutdown();

    }
    public static Runnable newRunnable(String msg){
        return () -> {
            System.out.println(Thread.currentThread().getName() + " : " + msg);
        };
    }
}
/*
submit method returns future
 */