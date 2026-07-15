package multithreading;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class _10ThreadPoolExecutorQueueSizeExample {
    public static void main(String[] args) {
        // Create a ThreadPoolExecutor with a bounded queue size of 5
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            2, // Core pool size
            4, // Maximum pool size
            60, // Keep-alive time
            TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(5), // Bounded queue with size 5
            new ThreadPoolExecutor.AbortPolicy() // Rejection policy
        );

        // Submit 10 tasks to the executor
        for (int i = 1; i <= 10; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Executing Task " + taskId + " on " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000); // Simulate task execution
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
    }
}
/*
 * Explanation of the Example:
1. ThreadPoolExecutor Configuration:

- Core Pool Size: 2 threads.
- Maximum Pool Size: 4 threads.
- Queue Size: 5 (using ArrayBlockingQueue).

2. Behavior:

- The first 2 tasks are executed immediately by the core threads.
- The next 5 tasks are added to the queue.
- If more tasks are submitted while the queue is full, additional threads (up to the maximum pool size) are created to handle them.
- If the queue is full and the maximum number of threads is reached, new tasks are rejected.

3. Rejection Policy:
- If the queue is full and the thread pool cannot accept more tasks, the ThreadPoolExecutor uses a rejection policy to handle the situation. Common rejection policies include:
    - AbortPolicy (default): Throws a RejectedExecutionException.
    - CallerRunsPolicy: The task is executed in the thread that submitted it.
    - DiscardPolicy: The task is silently discarded.
    - DiscardOldestPolicy: The oldest task in the queue is discarded, and the new task is added.
 */