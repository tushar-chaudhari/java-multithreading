package multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class _22SynchronisationIntro {
    public static void main(String[] args) throws InterruptedException {
        CounterIncrSynced counterUnsynced = new CounterIncrSynced();
         Thread[] threads = new Thread[5];
         // example of synchronised method
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() ->{
                counterUnsynced.increment();
            }, "Thread " + i);
            threads[i].start();
        }

        Thread.sleep(5000);

        CounterDecrSynced counterDecrSynced = new CounterDecrSynced();
         Thread[] decrThreads = new Thread[5];
         // example of synchronised block
        for (int i = 0; i < 5; i++) {
            decrThreads[i] = new Thread(() ->{
                counterDecrSynced.decrement();
            }, "Decr-Thread " + i);
            decrThreads[i].start();
        }

        Thread.sleep(5000);
        VolatileExample volatileExample = new VolatileExample();
        Thread workerThread = new Thread(() -> {
            volatileExample.runTask();
        }, "Worker-Thread");

        workerThread.start();
        Thread.sleep(2000); // Let the worker thread run for a while
        volatileExample.stopTask();
        workerThread.join(); // Wait for the worker thread to finish
        System.out.println("Main Thread : Worker thread has finished execution.");

        Thread.sleep(5000);
        AtomicIntegerExample atomicExample = new AtomicIntegerExample();
        Thread[] atomicThreads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            atomicThreads[i] = new Thread(() -> {
                atomicExample.incrementAtomicCount();
            }, "Atomic-Thread " + i);
            atomicThreads[i].start();
        }
        for(Thread t : atomicThreads){
            t.join();
        }
        System.out.println("Final Atomic Count: " + atomicExample.getAtomicCount());
    }
}
class CounterIncrSynced {
    private int count = 0;

    // Synchronized method to ensure thread-safe increment
    public synchronized void increment() {
        System.out.println("Synchronised Method - start Increment- " + Thread.currentThread().getName() + " is incrementing.");
        count++;
        System.out.println("Synchronised Method - Current Count: " + count);
        System.out.println("Synchronised Method - End Increment- " + Thread.currentThread().getName() + " is incrementing.");
    }

    public int getCount() {
        return count;
    }
}
class CounterDecrSynced {
    private int count = 100;
    private final Object lock = new Object();
    // Synchronized block to ensure thread-safe decrement
    public void decrement() {
        System.out.println("Non Synchronised part -> Post- Pre-Processing" + Thread.currentThread().getName() + " is doing other work.");
         // Non-critical section code can go here

         // Synchronized block to protect critical section
        synchronized (lock) {
            System.out.println("Synchronised Block - start Decrement- " + Thread.currentThread().getName() + " is decrementing.");
            count--;
            System.out.println("Synchronised Block - Current Count: " + count);
            System.out.println("Synchronised Block - End Decrement- " + Thread.currentThread().getName() + " is decrementing.");
        }

        System.out.println("Non Synchronised part -> Post-Processing" + Thread.currentThread().getName() + " is doing other work.");
         // More non-critical section code can go here
    }

    public int getCount() {
        return count;
    }
}
class VolatileExample {
    private volatile boolean running = false;

    public void runTask(){
        System.out.println("Worker Thread : starting execution.");
        int counter = 0;
        while(running){
            counter ++;
        }
        System.out.println("Worker Thread : Stopped execution at count: " + counter);
    }

    public void stopTask(){
        System.out.println("Main Thread : Stopping the worker thread.");
        running = false;
    }
}
class AtomicIntegerExample {
    // Example usage of AtomicInteger
    private AtomicInteger count = new AtomicInteger(0);
    private int counterWithoutAtomic = 100; // Not thread-safe
    public void incrementAtomicCount() {
        int newValue = count.incrementAndGet();  // Thread-safe atomic operation
        System.out.println(Thread.currentThread().getName() + " - Incremented Atomic Count to : " + newValue);
    }

    public void decrementNOnAtomicCount() {
        counterWithoutAtomic--; // Not thread-safe
    }

    public int getAtomicCount() {
        return count.get();
    }
}
/*
 * 1. What is Synchronization in Java?
 * - Synchronization is a mechanism that ensures that only one thread can access a shared resource or critical section of code at a time.
 * - It helps prevent data inconsistency and race conditions when multiple threads try to modify the same resource concurrently.    
 * 2. What does proper synchronization ensure?
 * - Mutual Exclusion: Only one thread can access the synchronized block or method at a time
 * - Visibility: Changes made by one thread to shared data are visible to other threads
 * 3. Methods of Synchronization:
 * a) Synchronized Methods: You can declare a method as synchronized using the synchronized keyword. This ensures that only one thread can execute the method at a time for a given object instance.
 *  - When we declare an entire method as synchronized, the lock is acquired on the object instance (for instance methods) or the class (for static methods).
 * b) Synchronized Blocks: You can also synchronize a specific block of code within a method using synchronized(this) or synchronized(someObject). This allows for more fine-grained control over synchronization.
 *  - The primary reason to use synchronized blocks over synchronized methods is to limit the scope of synchronization, which can improve performance by reducing contention among threads.(when we have additional work that doesn't need synchronisation)
 * c) Volatile Keyword: While not a synchronization mechanism per se, the volatile keyword can be used to ensure visibility of changes to variables across threads.
 *  - Visibility Guarantee: ✅
 *      - It ensures that changes in volatile variable are immediately visible to other threads, preventing from caching variable locally.
 *      - When a variable is declared as volatile, its value is always read from and written to main memory instead of threads local cache. 
 *  - Ordering Guarantee: ✅
 *     - It prevents instruction reordering by the compiler or CPU, ensuring that reads and writes to the volatile variable occur in the order specified in the code.
 *     - This is helpful when using flags or controlling execution flow to ensure instructions are executed in the intended order.
 *  - Mutual Exclusion: ❌
 *     - Volatile does NOT provide mutual exclusion (atomicity)
 *     - Even with volatile, operations like count++ are NOT thread-safe
 *     - count++ involves 3 operations: read → increment → write (multiple threads can interfere)
 *     - Multiple threads can still access/modify the variable simultaneously
 *  - Summary: Volatile is lighter and faster than synchronized, but it only provides visibility and ordering guarantees, not mutual exclusion.
 *  - When to use Volatile: ✅
 *     - Simple flag variables (boolean running)
 *     - One thread writes, others only read
 *     - No compound operations (like count++)
 *  - When to use Synchronized: 🔒
 *     - Need mutual exclusion
 *     - Compound operations (read-modify-write)
 *     - Multiple threads modify the same variable
 *  d) Atomic Variables: ⚛️ Thread-safe variables from java.util.concurrent.atomic package that support lock-free, thread-safe operations on single variables.
 *  - Key Features:
 *     - Lock-Free Thread Safety 🔓: Uses low-level CPU atomic instructions (Compare-And-Swap/CAS)
 *     - No need for synchronized blocks
 *     - Better performance than synchronized in high contention scenarios
 *     - Atomic Operations: Operations like increment, decrement, get, set are guaranteed to be atomic
 *     - No race conditions even with multiple threads
 *  - Common Atomic Classes:
 *     - AtomicInteger    // for int
 *     - AtomicLong       // for long
 *     - AtomicBoolean    // for boolean
 *     - AtomicReference  // for object references
 *  - Common Atomic Operations:
 *     - get()                    // Get current value
 *     - set(value)              // Set value
 *     - incrementAndGet()       // ++i (increment and return new value)
 *     - getAndIncrement()       // i++ (return old value then increment)
 *     - decrementAndGet()       // --i
 *     - getAndDecrement()       // i--
 *     - addAndGet(delta)        // Add delta and return new value
 *     - compareAndSet(expect, update) // If value is expect, set to update (returns true if successful)
 *  - Example with AtomicInteger:
 *     import java.util.concurrent.atomic.AtomicInteger;
 *     class Counter {
 *         private AtomicInteger count = new AtomicInteger(0);
 *         public void increment() {
 *             count.incrementAndGet();  // Thread-safe atomic operation
 *         }
 *         public int getCount() {
 *             return count.get();
 *         }
 *     }
 *  - When to use Atomic Variables: ⚛️
 *     - Single variable needs thread-safe updates
 *     - High contention scenarios (many threads updating)
 *     - Simple operations (increment, decrement, compare-and-set)
 *     - Performance is critical
 *     - Counters, flags, or single-value state management
 *  - Performance Comparison:
 *     Method          Performance    Use Case
 *     ═══════════════════════════════════════════════════════════════════════
 *     Volatile        Fastest ⚡     Read-heavy, single write, flags
 *     Atomic          Fast 🚀        Single variable updates, counters
 *     Synchronized    Slower 🐢      Multiple variables, complex logic
 *     ═══════════════════════════════════════════════════════════════════════
 *  - Atomic vs Volatile vs Synchronized:
 *     ❌ Volatile: count++ NOT thread-safe (read-modify-write in 3 steps)
 *     ✅ Atomic: count.incrementAndGet() IS thread-safe (single atomic operation)
 *     ✅ Synchronized: synchronized(lock) { count++; } IS thread-safe but slower
 * 4. Thread.join() Method:
 * - Purpose: Makes the calling thread wait until the thread on which join() is called has finished executing.
 * - How it works:
 *   a) Blocking Behavior: When thread1 calls thread2.join(), thread1 blocks (pauses) until thread2 completes.
 *   b) Thread Completion: Once thread2 finishes its run() method, thread1 resumes execution.
 *   c) Ensures Sequential Execution: Guarantees that one thread completes before another continues.
 * - Overloaded Versions:
 *   a) join() - Waits indefinitely until the thread terminates
 *   b) join(long millis) - Waits for specified milliseconds, then continues even if thread hasn't finished
 *   c) join(long millis, int nanos) - Waits for specified time with nanosecond precision
 * - Exception: Throws InterruptedException, which must be handled or declared
 * - Use Cases:
 *   a) When main thread needs to wait for worker threads to complete before proceeding
 *   b) When you need to ensure a specific order of execution across threads
 *   c) When collecting results from multiple threads before continuing
 * - Example Flow:
 *   workerThread.start();           // Main thread starts worker thread
 *   Thread.sleep(2000);             // Main thread sleeps
 *   volatileExample.stopTask();     // Main thread signals stop
 *   workerThread.join();            // Main thread WAITS here until worker finishes
 *   System.out.println("Done");     // This executes ONLY after worker completes
 */