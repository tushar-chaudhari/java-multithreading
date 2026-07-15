package _08_executorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _03_ExecutorServiceExample3 {
    public static void main(String[] args) {
//        both below implementation are same
//        ExecutorService executorService =
//                Executors.newSingleThreadExecutor();
        ExecutorService executorService =
                Executors.newFixedThreadPool(1);

        executorService.submit(() ->{
            System.out.println(Thread.currentThread().getName() + " is executing task 1");
        });

        executorService.shutdown();
    }
}
