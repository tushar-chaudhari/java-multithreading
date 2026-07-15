package multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class _16ThreadPoolExecutor {
    public static void main(String[] args) {
        ThreadPoolExecutor customPool = new ThreadPoolExecutor(
            2, // core pool size
            4, // maximum pool size
            60, // idle thread keep-alive time
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<Runnable>() // task queue
        );
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor)Executors.newFixedThreadPool(2);
        customPool.shutdown();
        threadPoolExecutor.shutdown();
    }
}
/*
 * ThreadPoolExecuotor is primary implementation of ExecutorService
 * Manages a pool of worker threads to execute tasks concurrently. 
 * 
 * You can create ThreadPoolExecutor objects in two ways:
 *  1. Using the ThreadPoolExecutor Constructor
 *  2. Using Factory Methods from Executors
 *  - ThreadPoolExecutor fixedPool = (ThreadPoolExecutor) Executors.newFixedThreadPool(2);
 *  - ThreadPoolExecutor cachedPool = (ThreadPoolExecutor) Executors.newCachedThreadPool();
 *  - ThreadPoolExecutor singleThreadPool = (ThreadPoolExecutor) Executors.newSingleThreadExecutor();
 
Executors.newFixedThreadPool(2);
                          ↓
                    Returns ExecutorService
The method returns an ExecutorService reference, NOT a ThreadPoolExecutor reference.
Why This Downcasting is Necessary : 
Looking at the return type:

public static ExecutorService newFixedThreadPool(int nThreads) {
    return new ThreadPoolExecutor(
        nThreads, nThreads,
        0L, TimeUnit.MILLISECONDS,
        new LinkedBlockingQueue<Runnable>()
    );
}
The method:

    Creates a ThreadPoolExecutor object (actual object)
    Returns it as an ExecutorService reference (upcasting)
    So you get ExecutorService type, not ThreadPoolExecutor type

The Problem:
    // What you get:
    ExecutorService executor = Executors.newFixedThreadPool(2);
                    ↑
                This is the actual return type
                
    // What you want:
    ThreadPoolExecutor threadPoolExecutor = Executors.newFixedThreadPool(2);
    // ✗ COMPILATION ERROR - Cannot assign ExecutorService to ThreadPoolExecutor

Why Downcasting is Needed
    You need to explicitly tell Java: "I know it's an ExecutorService, but I know it's actually a ThreadPoolExecutor object, so cast it for me."
    ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor)Executors.newFixedThreadPool(2);
                                        ↑
                                   Downcasting required
                                   
    // Now threadPoolExecutor has access to ThreadPoolExecutor-specific methods
    threadPoolExecutor.setCorePoolSize(5);
    threadPoolExecutor.setMaximumPoolSize(10);
+---------------------------+--------------------------------------------------+
| Concept                   | Details                                          |
+---------------------------+--------------------------------------------------+
| What is returned?         | ExecutorService (parent type)                    |
+---------------------------+--------------------------------------------------+
| What is actually created? | ThreadPoolExecutor (child type)                  |
+---------------------------+--------------------------------------------------+
| Why downcast?             | To access ThreadPoolExecutor-specific methods    |
+---------------------------+--------------------------------------------------+
| Is it safe?               | Yes, because newFixedThreadPool() always returns |
|                           | a ThreadPoolExecutor internally                  |
+---------------------------+--------------------------------------------------+
*/