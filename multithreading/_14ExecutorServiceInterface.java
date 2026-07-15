package multithreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class _14ExecutorServiceInterface {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        Executor executor = Executors.newFixedThreadPool(2);
        // notice the difference, execute and submit methods
        executor.execute(() ->{
            System.out.println("Task executed using Executor interface.");
        });
        
        Future<String> future =  executorService.submit(() ->{
            System.out.println("Task submitted using ExecutorService interface.");
            return "Hello from ExecutorService";
        });
        System.out.println(future.get());
        executorService.shutdown();
        ((ExecutorService) executor).shutdown();
    }
}
/*
 * Extends Executor Interface with Lifecycle Management
 * ExecutorService allows advanced Task handling with submit, invokeAll, shutdown and Future return values and tracking task completion.
 * 1. What is Executors ?
 *   - Factory and utility methods for Executor, ExecutorService, ScheduledExecutorService, ThreadFactory, and Callable classes defined in this package.
 *   - The Executors class is a utility class in the java.util.concurrent package that provides factory methods for creating different types of ExecutorService instances, such as thread pools.
 *   - It simplifies the creation and management of thread pools by providing convenient methods to create various types of executors.
 * 
 */
