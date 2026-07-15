package _08_executorService;

import java.util.concurrent.*;

public class _02_ExecutorServiceExample2 {
    public static void main(String[] args) {
        int corePoolSize = 10;
        int maxPoolSize = 20;
        long keepAliveTime = 3000;

        ExecutorService threadPoolExecutor =
                new ThreadPoolExecutor(corePoolSize,
                        maxPoolSize,
                        keepAliveTime,
                        TimeUnit.MILLISECONDS,
                        new ArrayBlockingQueue<>(128)
                );

        ExecutorService threadPoolExecutor2 =
                Executors.newFixedThreadPool(10);

        ScheduledExecutorService shcExecutorService =
                new ScheduledThreadPoolExecutor(10);

    }
}
