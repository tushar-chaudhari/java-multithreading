package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _06ThreadPool {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int i = 1; i <= 5; i++) {
            executor.submit(new WorkerThread(i));
        }

        executor.shutdown();
    }
}
class WorkerThread extends Thread {
    private int task;

    public WorkerThread(int task) {
        this.task = task;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is processing task: " + task);
        try {
            Thread.sleep(2000); // Simulate time taken to process the task
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " has completed task: " + task);
    }
}
/*
 * What is Thread Pool in Java?
 * - A Thread Pool is a collection of pre-instantiated reusable threads that can be used to execute tasks.
 * - It helps in managing a large number of threads efficiently by reusing existing threads instead of creating new ones for each task.
 * - This reduces the overhead of thread creation and improves performance, especially in applications with a high volume of short-lived tasks.
 * - The Executor framework in Java provides built-in support for thread pools through the ExecutorService interface and its implementations like ThreadPoolExecutor and ScheduledThreadPoolExecutor.
 * - Common methods to create thread pools include Executors.newFixedThreadPool(), Executors.newCachedThreadPool(), and Executors.newSingleThreadExecutor().    
 * - Thread pools can be configured with parameters such as core pool size, maximum pool size, keep-alive time, and work queue to control their behavior.   
 * - Properly managing thread pools is crucial to avoid resource exhaustion and ensure optimal application performance.
 * Example:
 * - In the above example, we create a fixed thread pool with 3 threads using Executors.newFixedThreadPool(3).
 * - We then submit 5 tasks to the thread pool using executor.submit(new WorkerThread(i)).
 * - The thread pool will manage the execution of these tasks, reusing the 3 threads to process the 5 tasks.
 * - Each WorkerThread simulates task processing by sleeping for 2 seconds.
 * - Finally, we call executor.shutdown() to gracefully shut down the thread pool after all tasks are completed.
 * - Output will show how threads are reused to process multiple tasks.
 * - Note: The actual thread names may vary in the output as they are managed by the Executor framework.
 * 
 * What are benifite of Thread Pool in Java?
 * - Improved Performance: Reduces the overhead of thread creation and destruction, leading to better performance, especially for applications with a high volume of short-lived tasks.
 * - Resource Management: Limits the number of concurrent threads, preventing resource exhaustion and ensuring optimal use of system resources.
 * - Reusability: Threads in the pool are reused for multiple tasks, reducing the need for frequent thread creation.
 * - Simplified Concurrency: The Executor framework provides a higher-level abstraction for managing threads, making it easier to implement concurrent applications.
 * - Scalability: Thread pools can be configured to handle varying workloads by adjusting parameters like core pool size and maximum pool size.
 * - Task Scheduling: Supports scheduling of tasks to be executed after a delay or periodically, enhancing application functionality.
 * - Improved Responsiveness: By managing threads efficiently, thread pools can help maintain application responsiveness, especially in server applications.
 * - Easier Error Handling: Centralized management of threads allows for better handling of exceptions and errors in concurrent tasks.
 * - Flexibility: Different types of thread pools (fixed, cached, single-threaded) can be used based on application requirements.
 * - Better Throughput: Efficient management of threads can lead to higher throughput in processing tasks.  
 */