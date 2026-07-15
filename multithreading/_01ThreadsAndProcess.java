package multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class _01ThreadsAndProcess {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        t1.start();
        t2.start();
        MyRunnable r1 = new MyRunnable();
        Thread t3 = new Thread(r1, "Thread-3"); 
        Thread t4 = new Thread(r1, "Thread-4");
        t3.start();

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Callable<String> c1 = new MyCallable("Callable-1");
        Callable<String> c2 = new MyCallable("Callable-2");
        
        try {
            Future<String> future1 =  executorService.submit(c1);
            Future<String> future2 = executorService.submit(c2);
            System.out.println("Result from first callable: \n" + future1.get()); // blocks until the result is available
            System.out.println("Result from second callable: \n" + future2.get()); // blocks until the result is available
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        t4.start();


        MyCallableWithTimeStamps c3 = new MyCallableWithTimeStamps("Callable-3");
        MyCallableWithTimeStamps c4 = new MyCallableWithTimeStamps("Callable-4");
        try{
            executorService.submit(c3);
            executorService.submit(c4);
        }catch(Exception e){

        }finally{
            executorService.shutdown();
        }
        

    }
}
/*
 * Output : why callable output is printed sequentially ?
Time →        ----------------------------------------------------------------------------------------------------------
Main Thread:   submit(c1) → submit(c2) → [BLOCKED on future1.get()] → print → [BLOCKED on future2.get()] → print
                                          ↓
Thread Pool:   [Callable-1 executing...]  [Callable-2 executing...]
               (both run concurrently but results printed sequentially)

*/

class MyThread extends Thread {
    public MyThread(String threadName) {
        super(threadName);
    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("MyThread - Thread: " + Thread.currentThread().getName() + " is running " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }

        }
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("MyRunnable - Runnable Thread: " + Thread.currentThread().getName() + " is running " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }

        }
    }
}

class MyCallable implements Callable<String> {
    private final String name;

    public MyCallable(String name) {
        this.name = name;
    }

    @Override
    public String call() throws Exception {
        StringBuilder result = new StringBuilder();
        try{
            for (int i = 0; i < 5; i++) {
                result.append("Mycallable - Callable Thread: ").append(name).append(" is running ").append(i).append("\n");
                Thread.sleep(500);
            }
        }catch(Exception e){
            // as we can throw checked exceptions from call method.
            throw new Exception("Exception in Callable: " + e.getMessage());
        }
        return result.toString();
    }
}

class MyCallableWithTimeStamps implements Callable<String> {
    private final String name;

    public MyCallableWithTimeStamps(String name) {
        this.name = name;
    }

    @Override
    public String call() throws Exception {
        StringBuilder result = new StringBuilder();
        try{
            for (int i = 0; i < 5; i++) {
                System.out.println("[" + System.currentTimeMillis() + "] " + "MyCallableWithTimeStamps Thread: " + name + " is running " + i);
                result.append("[").append(System.currentTimeMillis()).append("] Callable Thread: ").append(name).append(" is running ").append(i).append("\n");
                Thread.sleep(500);
            }
        }catch(Exception e){
            // as we can throw checked exceptions from call method.
            throw new Exception("Exception in Callable: " + e.getMessage());
        }
        return result.toString();
    }
}

/*
 * What is a Process?
 * A process is an instance of a program that is being executed. It contains the
 * program code and its current activity. Each process has its own memory space,
 * system resources, and at least one thread of execution.
 * 
 * What is a Thread?
 * A thread is the smallest unit of execution within a process. A process can
 * have multiple threads that share the same memory space and resources but
 * execute independently.
 * 
 * Considering Baking Cookies as a real-life example:
 * - Process: The entire activity of baking cookies can be considered a process.
 *   It includes all the steps involved, such as gathering ingredients, mixing
 *   dough, shaping cookies, and baking them in the oven.
 * - Thread: Within this process, you can have multiple threads. For example,
 *   one thread could be responsible for mixing the dough, another thread could
 *   be shaping the cookies, and a third thread could be baking them in the oven.
 *   Each of these threads operates independently but contributes to the overall
 *   process of baking cookies.
 * 
 * In summary, a process is the complete activity (baking cookies), while
 * threads are the individual tasks (mixing, shaping, baking) that make up that
 * activity.
 * 
 * In programming, threads allow for concurrent execution of tasks within a
 * single process, improving efficiency and performance, especially in I/O-bound
 * or high-latency operations.
 * 
 * Table which summarizes the differences:
 * -------------------------------------------------------------------------------
 * | Aspect            | Process                                   | Thread       |
 * -------------------------------------------------------------------------------
 * | Definition        | An instance of a program in execution     | The smallest |
 * |                   |                                           | unit of      |
 * |                   |                                           | execution    |
 * |                   |                                           | within a     |
 * |                   |                                           | process      |
 * -------------------------------------------------------------------------------
 * | Memory Space      | Has its own memory space                  | Shares       |
 * |                   |                                           | memory space |
 * |                   |                                           | with other   |
 * |                   |                                           | threads in   |
 * |                   |                                           | the same     |
 * |                   |                                           | process      |
 * -------------------------------------------------------------------------------
 * | Resource Sharing  | Does not share resources with other       | Shares       |
 * |                   | processes                                 | resources    |
 * |                   |                                           | (like file   |
 * |                   |                                           | handles,     |
 * |                   |                                           | database     |
 * |                   |                                           | connections) |
 * |                   |                                           | with other   |
 * |                   |                                           | threads in   |
 * |                   |                                           | the same     |
 * |                   |                                           | process      |
 * -------------------------------------------------------------------------------
 * | Communication     | Inter-process communication (IPC) is      | Threads can  |
 * |                   | required for communication between        | communicate  |
 * |                   | processes                                 | directly     |
 * |                   |                                           | with each    |
 * |                   |                                           | other since  |
 * |                   |                                           | they share   |
 * |                   |                                           | the same     |
 * |                   |                                           | memory space |
 * -------------------------------------------------------------------------------
 * | Overhead          | Higher overhead due to context switching  | Lower        |
 * |                   | and memory management                     | overhead as  |
 * |                   |                                           | threads are  |
 * |                   |                                           | lighter      |
 * |                   |                                           | weight than  |
 * |                   |                                           | processes    |
 * -------------------------------------------------------------------------------
 * | Creation Time     | Slower to create and manage               | Faster to    |
 * |                   |                                           | create and   |
 * |                   |                                           | manage       |
 * -------------------------------------------------------------------------------
 * | Isolation         | Processes are isolated from each other    | Threads are  |
 * |                   |                                           | not isolated |
 * |                   |                                           | and can      |
 * |                   |                                           | directly     |
 * |                   |                                           | affect each  |
 * |                   |                                           | other        |
 * -------------------------------------------------------------------------------
 * | Failure Impact    | Failure in one process does not affect    | Failure in   |
 * |                   | other processes                           | one thread   |
 * |                   |                                           | can affect   |
 * |                   |                                           | the entire   |
 * |                   |                                           | process      |
 * -------------------------------------------------------------------------------
 * | Use Cases         | Suitable for running multiple             | Suitable for |
 * |                   | applications or services                  | tasks that   |
 * |                   |                                           | require      |
 * |                   |                                           | concurrent   |
 * |                   |                                           | execution    |
 * |                   |                                           | within the   |
 * |                   |                                           | same         |
 * |                   |                                           | application  |
 * -------------------------------------------------------------------------------
 * 
 * A Block Diagram to illustrate the relationship between Processes and Threads:
 * -------------------------------------------------
 * |                   Process                     |
 * -------------------------------------------------
 * |               |               |               |
 * |    Thread 1   |    Thread 2   |    Thread 3   |
 * |               |               |               |
 * -------------------------------------------------
 * 
 * Real life Example of Process and Thread:
 * - Process: A web browser application (like Chrome or Firefox) running on your
 *   computer.
 * - Threads: Within the web browser process, there are multiple threads
 *   handling different tasks:
 *   - UI Thread: Responsible for rendering the user interface and handling user
 *     interactions.
 *   - Network Thread: Manages network requests and responses for loading web
 *     pages.
 *   - JavaScript Thread: Executes JavaScript code on web pages.
 *   - Rendering Thread: Handles the rendering of web page content.
 * 
 *   Each of these threads operates concurrently within the same web browser
 *   process, allowing for a responsive user experience while loading and
 *   interacting with web pages.
 * 
 * Key Features of Threads:
 * - Lightweight: Threads are lighter than processes, making them more efficient
 *   for concurrent execution.
 * - Shared Memory: Threads within the same process share memory space, allowing
 *   for easy communication and data sharing.
 * - Concurrency: Threads enable concurrent execution of tasks, improving
 *   application responsiveness and performance.
 * - Context Switching: Switching between threads is faster than switching
 *   between processes, reducing overhead.
 * - Synchronization: Mechanisms like locks and semaphores are used to manage
 *   access to shared resources among threads, preventing data corruption.
 * - Parallelism: On multi-core processors, threads can run in parallel,
 *   utilizing multiple CPU cores for better performance.
 * 
 * Difference between Creating a Thread by Extending Thread class vs Implementing Runnable interface:
 * - Extending Thread Class:
 *   - You create a new class that extends the Thread class.
 *   - You override the run() method to define the thread's behavior.
 *   - You create an instance of your class and call start() to begin execution.
 * - Implementing Runnable Interface:
 *   - You create a class that implements the Runnable interface.
 *   - You implement the run() method to define the thread's behavior.
 *   - You create an instance of Thread, passing your Runnable instance to its 
 *     constructor, and call start() to begin execution.
 * 
 * Tabular Difference between Thread vs Runnable vs Callable:
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Aspect            | Thread                                | Runnable                           | Callable                           |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Definition        | A class that represents a thread of   | An interface that defines a task   | An interface that defines a task   |
 * |                   | execution.                            | to be executed by a thread.        | that returns a result and may      |
 * |                   |                                       |                                    | throw an exception.                |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Return Type       | Does not return a value.              | Does not return a value.           | Returns a value of type V.         |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Exception Handling| Cannot throw checked exceptions       | Cannot throw checked exceptions    | Can throw checked exceptions.      |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Usage             | Used when you want to create a new    | Used when you want to define a     | Used when you need to perform a    |
 * |                   | thread with specific behavior.        | task that can be executed by a     | task that returns a result and     |
 * |                   |                                       | thread.                            | may throw exceptions.              |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Inheritance       | Extends the Thread class, limiting    | Implements the Runnable interface, | Implements the Callable interface, |
 * |                   | inheritance from other classes.       | allowing inheritance from other    | allowing inheritance from other    |
 * |                   |                                       | classes.                           | classes.                           |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Thread Creation   | Create an instance of the Thread      | Create an instance of Thread,      | Create an instance of Thread,      |
 * |                   | class and call start().               | passing the Runnable instance to   | passing the Callable instance to   |
 * |                   |                                       | its constructor, then call start().| its constructor, then call start().|
 * -------------------------------------------------------------------------------------------------------------------------------------
 * | Use Case          | When you need to create a thread with | When you want to define a task     | When you need to perform a task    |
 * |                   | specific behavior and do not need to  | that can be executed by multiple   | that returns a result and may      |
 * |                   | return a result.                      | threads.                           | throw exceptions.                  |
 * -------------------------------------------------------------------------------------------------------------------------------------
 * 
 * What is the difference between start and run method in Thread class?
 * - start() Method:
 *   - The start() method is used to initiate a new thread of execution.
 *   - When you call start(), it creates a new thread and calls the run() method
 *     in that new thread.
 *  - It allows the thread to run concurrently with other threads.
 *  - You should always call start() to begin a thread's execution.
 * - run() Method:
 *  - The run() method contains the code that defines the thread's behavior.
 *  - When you call run() directly, it does not create a new thread; instead, it
 *   executes the run() method in the current thread.
 *  - Calling run() directly does not provide concurrency; it behaves like a
 *  normal method call.
 *  - You should not call run() directly if you want to create a new thread.
 * 
 * can we call start method multiple times on same thread instance?
 * - No, you cannot call the start() method multiple times on the same thread
 *   instance. Once a thread has been started by calling start(), it enters the
 *  "Runnable" state and begins executing its run() method. If you attempt to
 *  call start() again on the same thread instance, it will throw an
 * IllegalThreadStateException.
 * 
 * What is Thread safety and how can it be achieved?
 * - Thread safety is a concept in concurrent programming that ensures that shared
 *   data or resources are accessed and modified by multiple threads in a way
 *  that prevents data corruption, inconsistencies, and unexpected behavior.
 *  A thread-safe program guarantees that the outcome of operations on shared
 * data remains consistent, regardless of the timing or interleaving of thread
 * execution.
 * - Thread safety can be achieved through various techniques:
 * 1. Synchronization: Using synchronized blocks or methods to control access to
 *  shared resources, ensuring that only one thread can access the resource at a
 * time.
 * 2. Locks: Utilizing explicit lock objects (e.g., ReentrantLock) to provide more
 *  fine-grained control over resource access.
 * 3. Atomic Variables: Using atomic classes (e.g., AtomicInteger, AtomicReference)
 *  that provide thread-safe operations without the need for explicit
 * synchronization.
 * 4. Immutable Objects: Designing objects to be immutable, meaning their state
 *  cannot be changed after creation, which eliminates the need for synchronization.
 * 5. Thread-local Storage: Using ThreadLocal variables to provide each thread with
 * its own instance of a variable, preventing shared access.
 * 6. Concurrent Collections: Utilizing thread-safe collections from the
 * java.util.concurrent package (e.g., ConcurrentHashMap, CopyOnWriteArrayList)
 * that handle synchronization internally.
 * 7. Avoiding Shared State: Minimizing the use of shared mutable state by designing
 *  components that do not rely on shared data.
 * 8. Properly Handling Exceptions: Ensuring that exceptions in one thread do not
 *  leave shared resources in an inconsistent state.
 * 9. Using Higher-Level Concurrency Utilities: Leveraging higher-level abstractions
 *  like Executors, which manage thread pools and task execution, reducing the
 * complexity of thread management.
 * 
 * What happens if an exeption occurs in a thread run method ?
 * - If an exception occurs in a thread's run() method and is not caught within
 * that method, the thread will terminate, and the exception will be propagated
 * to the thread's uncaught exception handler. By default, this handler prints
 * the stack trace of the exception to the standard error stream.
 * - If you want to handle exceptions in a thread more gracefully, you can
 * implement your own uncaught exception handler by using the
 * Thread.setDefaultUncaughtExceptionHandler() method or by setting an
 * uncaught exception handler for a specific thread using the
 * Thread.setUncaughtExceptionHandler() method.
 * - The exception doesn't propogate to the parent thread and doesn't affect the
 * other thread.
 */