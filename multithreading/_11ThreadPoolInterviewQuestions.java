package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class _11ThreadPoolInterviewQuestions {
    public static void main(String[] args) {
        System.out.println("Demonstrating shutdown():");
        demonstrateShutdown();

        System.out.println("\nDemonstrating shutdownNow():");
        demonstrateShutdownNow();
    }

    private static void demonstrateShutdown() {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit 5 tasks to the executor
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Shutdown - Task " + taskId + " is running.");
                try {
                    Thread.sleep(2000); // Simulate task execution
                } catch (InterruptedException e) {
                    System.out.println("Shutdown - Task " + taskId + " was interrupted.");
                }
                System.out.println("Shutdown - Task " + taskId + " completed.");
            });
        }

        // Initiate an orderly shutdown
        executor.shutdown();
        System.out.println("Executor shutdown() called.");

        try {
            // Wait for all tasks to complete
            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                System.out.println("Shutdown - Some tasks did not finish within the timeout.");
            } else {
                System.out.println("Shutdown - All tasks completed.");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static void demonstrateShutdownNow() {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit 5 tasks to the executor
        for (int i = 1; i <= 5; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("ShutdownNow - Task " + taskId + " is running.");
                try {
                    Thread.sleep(2000); // Simulate task execution
                } catch (InterruptedException e) {
                    System.out.println("ShutdownNow - Task " + taskId + " was interrupted.");
                }
                System.out.println("ShutdownNow - Task " + taskId + " completed.");
            });
        }

        // Forcefully shut down the executor
        System.out.println("Executor shutdownNow() called.");
        var pendingTasks = executor.shutdownNow();

        System.out.println("ShutdownNow - Number of tasks awaiting execution: " + pendingTasks.size());

        try {
            // Wait for all actively executing tasks to terminate
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("ShutdownNow - Some tasks did not terminate within the timeout.");
            } else {
                System.out.println("ShutdownNow - All tasks terminated.");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
class ThreadInterruptExample {

    public static void main(String[] args) {
        Thread workerThread = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is starting.");
                for (int i = 1; i <= 5; i++) {
                    System.out.println(Thread.currentThread().getName() + " is working on task " + i);
                    Thread.sleep(1000); // Simulate work
                }
                System.out.println(Thread.currentThread().getName() + " has completed all tasks.");
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
        });

        workerThread.start();

        // Interrupt the worker thread after 3 seconds
        try {
            Thread.sleep(3000); // Main thread sleeps for 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Main thread is interrupting the worker thread.");
        workerThread.interrupt();
    }
}

/*
 * 1. What happens to a thread in a thrad pool when it finishes executing a task?
 *  - When a thread in a thread pool finishes executing a task, it does not terminate. Instead, it returns to the pool and becomes available to execute new tasks. This reuse of threads helps improve performance by reducing the overhead associated with creating and destroying threads for each task.
 * 2. How does queue size affect the behavior of a ThreadPoolExecutor?
 *  - The queue size in a ThreadPoolExecutor determines how many tasks can be waiting for execution when all core threads are busy. A larger queue size allows more tasks to be queued, which can help handle bursts of incoming tasks without immediately creating new threads. However, if the queue is too large, it can lead to increased memory usage and potential delays in task execution. Conversely, a smaller queue size may lead to more frequent thread creation, which can increase overhead but may improve responsiveness for time-sensitive tasks.
 *  - If the queue size reaches capacity and all threads are busy, the ThreadPoolExecutor will create new threads up to the maximum pool size to handle incoming tasks. If the maximum pool size is also reached, new tasks will be rejected based on the configured rejection policy.
 *  - If the queue size is small then new addtional threads will be created more frequently to handle incoming tasks, which can lead to higher resource consumption and context switching overhead.
 *  - If the queue size is large, tasks may wait longer in the queue before being executed, which can lead to increased latency for task processing.
 * 3. What is the difference between shutdown() and shutdownNow() methods in ExecutorService?
 *  - The shutdown() method initiates an orderly shutdown of the ExecutorService. It stops accepting new tasks but allows previously submitted tasks to complete before terminating the threads in the pool.
 *  - The shutdownNow() method, on the other hand, attempts to stop all actively executing tasks and halts the processing of waiting tasks. It returns a list of tasks that were awaiting execution. This method interrupts the threads in the pool, which may lead to incomplete task execution.
 *  - In summary, shutdown() allows for graceful termination of tasks, while shutdownNow() forces an immediate shutdown, potentially interrupting ongoing tasks.
 *  - shutdown() initiates an orderly shutdown, No new tasks are accepted. Already submitted tasks are allowed to complete.
 * 4. Can a thread in TIMED_WAITING state move directly to TERMINATED state ?
 *  - No, a thread in the TIMED_WAITING state cannot move directly to the TERMINATED state. A thread in TIMED_WAITING is waiting for a specified period of time or until a specific condition is met (e.g., sleeping, waiting with a timeout). To transition to the TERMINATED state, the thread must first complete its execution or be interrupted. Once the thread finishes its run method or is explicitly stopped, it can then move to the TERMINATED state.
 * 5. What is thread startvation and how can it be avoided in thread pools?
 *  - Thread starvation occurs when certain threads in a thread pool are unable to gain access to necessary resources or CPU time to execute their tasks, leading to prolonged waiting times or indefinite blocking. This can happen due to factors such as high-priority tasks monopolizing resources, improper thread pool configuration, or resource contention.
 *  - To avoid thread starvation in thread pools, consider the following strategies:   
 *  - Use Fair Scheduling: Implement fair scheduling policies to ensure that all threads get a chance to execute their tasks.   
 * - Limit Task Priorities: Avoid assigning excessively high priorities to certain tasks that could starve lower-priority tasks.    
 * - Monitor Thread Pool Usage: Regularly monitor the thread pool to identify and address potential starvation issues.   
 * - Adjust Thread Pool Size: Configure the thread pool size appropriately based on the workload to ensure sufficient threads are available to handle tasks.   
 * - Use Timeouts: Implement timeouts for tasks that may block for extended periods, allowing   other threads to proceed.   
 * - Avoid Long-Running Tasks: Break down long-running tasks into smaller, manageable units to prevent them from monopolizing threads.  
 * - Resource Management: Ensure that shared resources are managed effectively to minimize contention among threads.    
 * By implementing these strategies, you can help mitigate the risk of thread starvation in thread pools and ensure more equitable resource allocation among threads.   
 */