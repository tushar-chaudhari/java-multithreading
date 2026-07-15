package multithreading;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class _19SomeExecutorServiceMethods {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(() -> System.out.println("Task executed using execute() method."));
        executorService.submit(() -> System.out.println("Task submitted using submit() method."));

        executorService.submit(() -> {
            System.out.println("This task returns a result, submitted using submit(). we are submitting a callable task.");
            return "Result from submit()";
        });
        

        // Example of invokeAll()
        List<Callable<String>> tasks = Arrays.asList(
            () -> {
                TimeUnit.SECONDS.sleep(1);
                return "Task 1 result";
            },
            () -> {
                TimeUnit.SECONDS.sleep(2);
                return "Task 2 result";
            },
            () -> {
                TimeUnit.SECONDS.sleep(3);
                return "Task 3 result";
            }
        );
        List<Future<String>> results = executorService.invokeAll(tasks);
        for (Future<String> result : results) {
            System.out.println("Result: " + result.get());
        }

        List<Future<String>> resultsWithSpecificTimeOutFunctionality = executorService.invokeAll(tasks, 2, TimeUnit.SECONDS);
        executorService.shutdown();
    }
}
/*
 * - execute()
 * - submit()
 * - invokeAll()
 * - If tasks fails (throws an Exception), future.get() will throw an ExecutionException
 * - If we use execute() method, and task throws an Exception, the exception is handled by the Executor's UncaughtExceptionHandler, and the thread may terminate.
 * - If we use submit() method, and task throws an Exception, the exception is captured and stored in the Future object. The thread continues to run.   
 * - Use future.isDone() or future.isCancelled() to check if the task status.
 * 1. what is difference between execute() and submit() ?
 * 2. How does ThreadPoolExecutor decide whether to create a new thread or queue a task ?
 * 3. What happens if you don't explicitly shuut down an ExecutorService ?
 * 4. What is the difference between scheduleAtFixedrate and scheduleWithFixedDelay methods ?
 *  - scheduleAtFixedRate: Schedules a task to run at a fixed rate, meaning it will attempt to run the task at regular intervals, regardless of how long the task takes to execute. If a task takes longer than the specified interval, the next execution will start immediately after the current one finishes.(tasks might overlap if they take longer than the interval)
 *  - scheduleWithFixedDelay: Schedules a task to run with a fixed delay between the end of one execution and the start of the next. This means that the next execution will only start after the current task has completed and the specified delay has passed, ensuring that there is a consistent delay between executions, regardless of how long each task takes to execute.
 */
