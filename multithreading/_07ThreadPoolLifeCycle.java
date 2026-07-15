package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _07ThreadPoolLifeCycle {
    public static void main(String[] args) {
        // step 1: Create a thread pool with a fixed number of threads
        int poolSize = 3;
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        // step 2: Submit tasks to the thread pool
        for (int i = 1; i <= 5; i++) {
            executor.submit(new Task(i));
        }
        // step 3: Shutdown the thread pool gracefully
        executor.shutdown();
        // step 4: Wait for all tasks to complete
        System.out.println("Thread Pool Shutdown Initiated.");
        try {
            if (!executor.awaitTermination(60, java.util.concurrent.TimeUnit.SECONDS)) {
                executor.shutdownNow(); // Force shutdown if tasks did not finish in time
            }
        } catch (InterruptedException e) {
            executor.shutdownNow(); // Force shutdown on interruption
        }
        System.out.println("All tasks submitted.");
        // Note: The actual thread states will be visible in a debugger or by adding logging in the task run method.
        // The states will transition through RUNNABLE, TIMED_WAITING (during sleep), WAITING (during wait), and TERMINATED (after completion).
        // Once shutdown is complete, alll threads that were processing tasks(RUNNING, BLOCKED, WAITING, TIMED_WAITING) will have completed their work or been interrupted and will eventually reach the TERMINATED state.
    }
}
class Task implements Runnable {
    private int taskId;

    public Task(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void  run() {
        // Log the start of the task
        System.out.println(Thread.currentThread().getName() + " - Starting Task " + taskId);
        // Thread state: RUNNABLE (actively running the task)

        try {
            // Simulate TIMED_WAITING state
            System.out.println("Task " + taskId + " is sleeping...");
            Thread.sleep(2000); // Sleep for 2 seconds
        } catch (InterruptedException e) {
            // Handle interruption during sleep
            System.out.println("Task " + taskId + " was interrupted while sleeping.");
            // Thread state: RUNNABLE (interrupted and resuming execution)
        }

        synchronized (this) {
            try {
            // Simulate WAITING state
            System.out.println("Task " + taskId + " is waiting...");
            wait(1000); // Wait for 1 second
            } catch (InterruptedException e) {
            // Handle interruption during wait
            System.out.println("Task " + taskId + " was interrupted while waiting.");
            // Thread state: RUNNABLE (interrupted and resuming execution)
            }
        }

        // Log the completion of the task
        System.out.println("Task " + taskId + " has completed.");
        // Thread state: TERMINATED (task execution is complete)
    }
}
/*
 * 1. What are benifits of using a thread pool?
 *  - Resource Management: Thread pools limit the number of concurrent threads, reducing resource consumption.
 *  - Performance Improvement: Reusing threads from the pool reduces the overhead of thread creation and destruction.
 *  - Task Management: Thread pools provide a structured way to manage and schedule tasks.
 *  - Scalability: Thread pools can be adjusted to handle varying workloads efficiently.
 * 2. What are different types of thread pools in Java?
 *  - Fixed Thread Pool: A pool with a fixed number of threads.
 *  - Cached Thread Pool: A pool that creates new threads as needed and reuses existing ones.
 *  - Single Thread Pool: A pool with a single thread that executes tasks sequentially.
 *  - Scheduled Thread Pool: A pool that can schedule tasks to run after a delay or periodically.
 * 3. Block diagram of Thread Pool Life Cycle:
 * 
 * +-------------------+        +-------------------+        +-------------------------+        +-----------------------+
 * |   New/Created     | -----> |  Running/Active   | -----> | Completed/Terminated    | -----> | Shutdown/Terminated   |
 * +-------------------+        +-------------------+        +-------------------------+        +-----------------------+
 * |                   |        |                   |        |                         |        |                       |
 * | - Threads are     |        | - Threads are     |        | - Threads have          |        | - Thread pool is      |
 * |   created and     |        |   actively        |        |   completed their       |        |   shut down, no       |
 * |   initialized.    |        |   executing tasks.|        |   tasks.                |        |   new tasks are       |
 * |                   |        |                   |        |                         |        |   accepted.           |
 * +-------------------+        +-------------------+        +-------------------------+        +-----------------------+
 * 
 * 4. Thread States in Thread Pool Life Cycle:
 * - NEW: When a thread is created but not yet started. 
 * - RUNNABLE: When a thread is actively executing tasks.
 * - BLOCKED: When a thread is waiting to acquire a lock.
 * - WAITING: When a thread is waiting indefinitely for another thread to perform a particular action.
 * - TIMED_WAITING: When a thread is waiting for a specified period.
 * - TERMINATED: When a thread has completed its execution. 
 */