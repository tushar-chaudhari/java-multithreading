package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class _21SomeInterviewQuestions {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(() -> System.out.println("Task executed using execute() method."));
        executorService.submit(() -> {
            System.out.println("Task submitted using submit() method."); 
            return "Result from submit";
        });

        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
            2, // corePoolSize: Minimum number of threads to keep in the pool, even if they are idle.
            4, // maximumPoolSize: Maximum number of threads allowed in the pool.
            60, // keepAliveTime: Time for which idle threads above corePoolSize are kept alive.
            TimeUnit.SECONDS, // unit: Time unit for the keepAliveTime.
            new LinkedBlockingQueue<>(10) // workQueue: Queue to hold tasks before they are executed.
        );

        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
        scheduledExecutorService.scheduleAtFixedRate(
            () -> {
            System.out.println("Scheduled Task executed at: " + System.currentTimeMillis());
            },
            0, // initialDelay: Delay before the first execution of the task.
            2, // period: Interval between the start of consecutive executions.
            TimeUnit.SECONDS // unit: Time unit for the initialDelay and period.
        );

        scheduledExecutorService.scheduleWithFixedDelay(
            () -> {
            System.out.println("Scheduled Fixed delayed Task executed at: " + System.currentTimeMillis());
            },
            0, // initialDelay: Delay before the first execution of the task.
            2, // delay: Delay between the end of one execution and the start of the next.
            TimeUnit.SECONDS // unit: Time unit for the initialDelay and delay.
        );
        scheduledExecutorService.shutdown();
        executorService.shutdown();
        threadPoolExecutor.shutdown();

    }
}
/*
 * 1. What is difference between execute() and submit() methods in ExecutorService ?
 * - execute() method is used to submit a Runnable task for execution, it does not return any value.
 * - submit() method can accept both Runnable and Callable tasks, and it returns a Future object that can be used to retrieve the result of the task or check its status.
 * 
 * 2. How does ThreadPoolExecutor decide whether to create a new Thread or queue the task ?
 * - If the number of running threads is less than corePoolSize, a new thread is created to handle the request, even if other worker threads are idle.
 * - If the number of running threads is equal to or greater than corePoolSize, the task is added to the work queue.
 * - If the work queue is full and the number of running threads is less than maximumPoolSize, a new thread is created to handle the request.
 * - If the work queue is full and the number of running threads is equal to maximumPoolSize, the task is rejected according to the RejectedExecutionHandler.
 * 
 * 3. What happens if you don't explicitly shutdown an ExecutorService ?
 * - If you don't explicitly shut down an ExecutorService, the application may not terminate as the executor's threads may still be running or waiting for new tasks.
 * - This can lead to resource leaks and prevent the JVM from exiting, as the executor's threads are typically non-daemon threads.
 * - It is a good practice to always shut down the ExecutorService using shutdown() or shutdownNow() methods to ensure proper resource management.
 * - Always call shutDown() or shutDownNow() to terminate the ExecutorService and release resources.
 * 
 * 4. What is the difference between scheduledAtFixedRate and scheduledWithFixedDelay in ScheduledExecutorService ?
 * - scheduledAtFixedRate: Schedules a task to run at a fixed rate, meaning that the task is scheduled to run at regular intervals, regardless of how long the previous execution took. If a task takes longer than the specified period, the next execution will start immediately after the previous one finishes. Task execution may overlap if the task duration exceeds the period.
 * - scheduledWithFixedDelay: Schedules a task to run with a fixed delay between the end of one execution and the start of the next. This means that the delay period starts counting only after the previous execution has completed, ensuring a consistent delay between executions.
 * - A diagram to illustrate fixed rate(with overlapping) vs fixed delay scheduling:
 *
 * scheduledAtFixedRate:
 * |<---period--->|<---period--->|<---period--->|
 * | Task 1       | Task 2       | Task 3       |
 * |<---Execution--->|<---Execution--->|<---Execution--->|
 *
 * scheduledWithFixedDelay:
 * |<---Execution--->|<---delay--->|<---Execution--->|<---delay--->|
 * | Task 1          |             | Task 2          |             |
 * 
 * 5. How can you handle excpetions thrown by tasks executed in an ExecutorService ?
 * - When using execute() method, uncaught exceptions are handled by the Executor's UncaughtExceptionHandler, and the thread may terminate.
 * - When using submit() method, exceptions are captured and stored in the Future object. The thread continues to run.   
 * - You can use future.get() to retrieve the result of the task, which will throw an ExecutionException if the task threw an exception.
 */
