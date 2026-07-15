package multithreading;

public class _05ThreadLifeCycle {
    
}
/*
 * Thread lifecycle states diagram:
 * 
NEW --------------------> RUNNABLE --------------------> TERMINATED
                             ^  | 
                             |  |
                             v  v
                        WAITING / TIMED_WAITING
                             BLOCKED
 * 
 * States:
 * 1. NEW: A thread that has been created but not yet started.
 * 2. RUNNABLE: A thread that is ready to run but waiting for CPU time.
 * 3. BLOCKED: A thread that is waiting for a monitor lock to enter a synchronized block/method.
 * 4. WAITING: A thread that is waiting indefinitely for another thread to perform a specific action.
 * 5. TIMED_WAITING: A thread that is waiting for another thread to perform an action for up to a specified time.
 * 6. TERMINATED: A thread that has completed execution.
 * 
 * How a thread goes to waiting / timed_waiting state from New State?
 * - When we call start() method on a thread, it moves from New state to Runnable state.
 * - The thread scheduler then allocates CPU time to the thread, allowing it to run.
 * - If the thread calls wait() method, it moves to Waiting state.
 * - If the thread calls sleep() method with a specified time, it moves to Timed_Waiting state.
 * - If the thread tries to access a synchronized block/method that is already locked by another thread, it moves to Blocked state.
 * - Once the waiting time is over or the lock is released, the thread moves back to Runnable state.
 * - Finally, when the thread completes its execution, it moves to Terminated state.
 */