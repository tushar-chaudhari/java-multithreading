package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _09FixedThreadPoolCachedThreadPoolThreadExecutorServiceDifference {

}
class CPUIntensiveTasks {
    /*
     * Example usage of FixedThreadPool for CPU Intensive Tasks
     */
    public void executeTasks() {
        int numberOfCores = Runtime.getRuntime().availableProcessors();
        ExecutorService executor = Executors.newFixedThreadPool(numberOfCores);

        for (int i = 0; i < 20; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Executing CPU Intensive Task " + taskId + " on " + Thread.currentThread().getName());
                // Simulate CPU intensive work
                long sum = 0;
                for (long j = 0; j < 1_000_000_000L; j++) {
                    sum += j;
                }
                System.out.println("Completed Task " + taskId + " with result: " + sum);
            });
        }

        executor.shutdown();
    }
}

class IOBoundTasks {
    /*
     * Example usage of CachedThreadPool for I/O Bound Tasks
     */
    public void executeTasks() {
        ExecutorService executor = Executors.newCachedThreadPool();

        for (int i = 0; i < 20; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Executing I/O Bound Task " + taskId + " on " + Thread.currentThread().getName());
                try {
                    // Simulate I/O operation with sleep
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Completed I/O Task " + taskId);
            });
        }

        executor.shutdown();
    }
}
/*
 * 1. What is the difference between FixedThreadPool, CachedThreadPool, and ThreadPoolExecutor?
 *
 * +------------------+--------------------------------------+-----------------------------------------------------+------------------------------------------------------+
 * | Feature          | FixedThreadPool                      | CachedThreadPool                                    | ThreadPoolExecutor                                   |
 * +------------------+--------------------------------------+-----------------------------------------------------+------------------------------------------------------+
 * | Thread Count     | Fixed number of threads.             | Dynamically creates threads as needed               | Fully customizable thread pool.                      |
 * | Thread Reuse     | Reuses threads after task completion.| Reuses threads if available, else creates new ones. | Fully configurable behavior.                         |
 * | Idle Threads     | Threads remain alive even if idle.   | Terminates threads if idle for 60 seconds.          | Configurable keep-alive time for idle threads.       |
 * | Use Case         | Best for a fixed number of tasks.    | Best for short-lived asynchronous tasks.            | Suitable for advanced custom thread pool management. |
 * +------------------+--------------------------------------+-----------------------------------------------------+------------------------------------------------------+
 * 2. When to use each?
 * - FixedThreadPool: Use when you have a known number of concurrent tasks and want to limit resource usage.(CPU Intensive tasks, fixed number of threads equal to number of cores for effective CPU utilization.)
 * - CachedThreadPool: Use for applications with many short-lived tasks that can benefit from thread reuse.(I/O bounds tasks, where threads can be created and destroyed dynamically based on demand.)
 * - ThreadPoolExecutor: Use when you need fine-grained control over thread pool behavior, such as custom queueing, rejection policies, or thread management.
 * 3. Cons of each:
 * - FixedThreadPool: Can lead to resource underutilization if the number of threads is not optimal for the workload.
 * - CachedThreadPool: Can lead to resource exhaustion if too many threads are created for a high volume of tasks.
 * - ThreadPoolExecutor: More complex to configure and manage compared to the other two.    
 * 4. Benifits of FixedThreadPool and CachedThreadPool:
 * - FixedThreadPool: Predictable resource usage, easier to manage concurrency.
 * - CachedThreadPool: Flexibility in handling varying workloads, efficient for short-lived tasks.
 * 5. Summary:
 * - Choose FixedThreadPool for controlled concurrency with a known number of tasks.
 * - Choose CachedThreadPool for dynamic workloads with many short-lived tasks.
 * - Choose ThreadPoolExecutor for advanced use cases requiring custom thread pool behavior.
 * - With a fixed thread pool, the threads exists for a lifetime of executor service, whereas in cached thread pool, threads are terminated if they are idle for 60 seconds.
 */