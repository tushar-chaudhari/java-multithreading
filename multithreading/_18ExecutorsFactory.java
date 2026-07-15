package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class _18ExecutorsFactory {
    public static void main(String[] args) {
        ExecutorService fixedThreadPool = Executors.newFixedThreadPool(2);
        ExecutorService cachedThreadPool = Executors.newCachedThreadPool();
        ScheduledExecutorService scheduledPool = Executors.newScheduledThreadPool(2);
        ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();

        fixedThreadPool.shutdown();
        cachedThreadPool.shutdown();
        scheduledPool.shutdown();
        singleThreadExecutor.shutdown();
    }
}
/*
 * What is Executors ?
 *  - Factory and utility methods for Executor, ExecutorService, ScheduledExecutorService, ThreadFactory, and Callable classes defined in this package.
 * - The Executors class is a utility class in the java.util.concurrent package that provides factory methods for creating different types of ExecutorService instances, such as thread pools.
 * - It simplifies the creation and management of thread pools by providing convenient methods to create various types of executors.
 * 
 * 2. Common Factory Methods in Executors class:
 *  - newFixedThreadPool(int nThreads): Creates a thread pool with a fixed number of threads.
 *  - newCachedThreadPool(): Creates a thread pool that can dynamically adjust the number of threads based on demand.
 *  - newSingleThreadExecutor(): Creates an executor that uses a single worker thread.
 */
