package multithreading;

import java.util.concurrent.Executor;

public class _13ExecutorInterface {
    public static void main(String[] args) {
        // below executor is a example of Annonymous Class implementing Executor interface
        Executor executor = new Executor() {
            @Override
            public void execute(Runnable command) {
                // Simple implementation: run the task in a new thread
                new Thread(command).start();
            }
        };
        executor.execute(() -> System.out.println("Task is running using Executor interface."));
    }
}
/*
Base Interface defining Task Execution

Executor Interface Overview
    - The Executor interface is a fundamental part of Java’s concurrency API, introduced in Java 5 (java.util.concurrent). It provides a simple, standardized way to decouple task submission from the mechanics of how each task will be run, including thread use, scheduling, etc.

Purpose
    - The Executor interface acts as a wrapper for executing Runnable tasks.
    - It allows for flexible execution strategies (e.g., using thread pools, scheduling, or single-threaded execution).

Common Implementations
    - ThreadPoolExecutor: Executes tasks using a pool of threads.
    - ScheduledThreadPoolExecutor: Supports scheduled and periodic task execution.
    - ExecutorService: Extends Executor with lifecycle management (shutdown, submit, etc.).
    - Executors Utility Class: Provides factory methods for common executor types (newFixedThreadPool, newCachedThreadPool, etc.).
Definition
    - The Executor interface has a single method:
        void execute(Runnable command);
    - This method accepts a Runnable task and executes it according to the implementation’s strategy.

    public interface Executor {
        void execute(Runnable command);
    }
*/