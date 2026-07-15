package _08_executorService;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class _08_ExecutorServiceExample8 {
    public static void main(String[] args) {
        ExecutorService executorService =
                Executors.newFixedThreadPool(3);

        // Stop accepting new tasks, but allow already submitted tasks to complete.
        // graceful shutdown
        // blocking call
        executorService.shutdown();

        // Try to stop currently running tasks and return tasks that were waiting in the queue.
        // forceful shutdown
        List<Runnable> runnables =
                executorService.shutdownNow();

        // First, try to stop the executor immediately using shutdownNow().
        // Then wait up to 3000 milliseconds, meaning 3 seconds, for the executor to
        // completely terminate.
        try{
            executorService.awaitTermination(
                    3000L, TimeUnit.MILLISECONDS
            );
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
