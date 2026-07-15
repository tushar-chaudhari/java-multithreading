package _08_executorService;

import java.util.concurrent.*;

public class _11_ExecutorServiceVirtualThreads {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor();
        executorService.submit(() -> {
            System.out.println("This is a task running in a virtual thread");
        });

        Callable<String> callable =
                new Callable<String>() {
                    @Override
                    public String call() throws Exception {
                        System.out.println("Callable executed by virtual Thread");
                        return "Result from Callable";
                    }
                };

        Future<String> futureResult = executorService.submit(callable);

        try {
            System.out.println(futureResult.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
/*
1. You can handle many blocking tasks efficiently
executorService.submit(() -> {
    Thread.sleep(1000);
    System.out.println("Done");
});
With normal threads, creating 10,000 platform threads is very expensive and may crash or slow down the system.
With virtual threads, this is much cheaper because when a virtual thread blocks, the JVM can unmount it from the underlying platform thread and use that platform thread for other virtual threads.

 */