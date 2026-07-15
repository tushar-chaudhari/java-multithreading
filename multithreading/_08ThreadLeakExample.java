package multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class _08ThreadLeakExample {

    public static void main(String[] args) {
        ThreadLeakSimulator simulator = new ThreadLeakSimulator();
        simulator.simulateThreadLeak();

        ThreadLeakSimulatorFixed simulatorFixed = new ThreadLeakSimulatorFixed();
        simulatorFixed.simulateWithThreadPool();
    }
}

class ThreadLeakSimulator {

    public void simulateThreadLeak() {
        // Simulating a thread leak by creating threads in an infinite loop
        while (true) {
            Thread thread = new Thread(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " is running.");
                    Thread.sleep(1000); // Simulate some work
                } catch (InterruptedException e) {
                    System.out.println(Thread.currentThread().getName() + " was interrupted.");
                }
            });

            thread.start(); // Start the thread
        }
    }
}
/*
 * 1. What is Thread Leak?
 * Thread leak occurs when threads are created but not properly terminated or reused, leading to resource exhaustion.
 * This can happen in applications that create a large number of threads without managing their lifecycle effectively.
 * A Thread waiting indefinitely for a signal can cause a thread leak as well.Use timeouts to prevent this while acquiring locks or waiting for conditions.
 * If a thread didn't get notified by other thread in TIME_WAITING state, it will wait till it finishes its bounding time and can continue execution.
 * Avoid Thread leaks by ensuring threads don't get stuck in WAITING or BLOCKED States.
 * 2. Consequences of Thread Leak:
 * - Resource Exhaustion: Each thread consumes system resources (memory, CPU). Excessive threads
 * can lead to OutOfMemoryError or system instability.
 * - Performance Degradation: Context switching between a large number of threads can degrade performance.  
 * - Application Crashes: In severe cases, thread leaks can cause the application to crash or become unresponsive.
 * 3. Preventing Thread Leak:  
 * - Use Thread Pools: Instead of creating new threads for each task, use thread pools (e.g., ExecutorService) to manage a fixed number of threads.
 * - Properly Terminate Threads: Ensure that threads complete their tasks and terminate properly.
 * - Monitor Thread Usage: Regularly monitor the number of active threads in your application to detect potential leaks early.
 * - Avoid Unbounded Thread Creation: Implement limits on thread creation to prevent excessive resource consumption. 
 */

 class ThreadLeakSimulatorFixed {

    public void simulateWithThreadPool() {
        // Use a fixed thread pool to manage threads
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 100; i++) {
            executor.submit(() -> {
                try {
                    System.out.println(Thread.currentThread().getName() + " is running.");
                    Thread.sleep(1000); // Simulate some work
                } catch (InterruptedException e) {
                    System.out.println(Thread.currentThread().getName() + " was interrupted.");
                }
            });
        }

        executor.shutdown(); // Gracefully shut down the thread pool
    }
}