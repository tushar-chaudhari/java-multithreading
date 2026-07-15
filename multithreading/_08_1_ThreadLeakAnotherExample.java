package multithreading;

public class _08_1_ThreadLeakAnotherExample {

    public static void main(String[] args) {
        SharedResourceR1 sharedResource = new SharedResourceR1();

        Thread t1 = new Thread(() -> sharedResource.waitWithTimeout(), "Thread-1");
        Thread t2 = new Thread(() -> sharedResource.waitWithTimeout(), "Thread-2");
        Thread notifier = new Thread(() -> sharedResource.notifyThreads(), "Notifier");

        t1.start();
        t2.start();
        notifier.start();
    }
}

class SharedResourceR1 {
    private final Object lock = new Object();

    public void waitWithTimeout() {
        synchronized (lock) {
            try {
                System.out.println(Thread.currentThread().getName() + " is waiting with a timeout.");
                lock.wait(3000); // Wait for a maximum of 3 seconds
                System.out.println(Thread.currentThread().getName() + " resumed after timeout or notification.");
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
        }
    }

    public void notifyThreads() {
        synchronized (lock) {
            try {
                Thread.sleep(2000); // Simulate some work
                System.out.println(Thread.currentThread().getName() + " is notifying one thread.");
                lock.notify(); // Notify one waiting thread
                Thread.sleep(2000); // Simulate more work
                System.out.println(Thread.currentThread().getName() + " is notifying another thread.");
                lock.notify(); // Notify another waiting thread
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
        }
    }
}
/*
 * Explanation:
1. Timed Waiting with wait(milliseconds):
    - Threads call wait(3000) to wait for a maximum of 3 seconds.
    - If no notification is received within 3 seconds, the thread resumes execution automatically.

2. Notifier Thread:
    - The notifier thread calls notify() to wake up one waiting thread.
    - It simulates some work between notifications to demonstrate staggered notifications.

3. Prevention of Thread Leak:
    - By using wait(milliseconds), threads do not wait indefinitely. This prevents thread leaks caused by threads waiting forever for a signal.

Key Points:
1. Timeouts Prevent Indefinite Waiting:
    - Threads waiting indefinitely for a signal can cause thread leaks. Using wait(milliseconds) ensures that threads resume execution after a timeout.
2. Graceful Notification:
    - The notify() method is used to wake up waiting threads. This ensures that threads do not remain in the waiting state unnecessarily.
3. Avoiding Resource Exhaustion:
    - By ensuring that threads do not wait indefinitely, you prevent resource exhaustion and improve the stability of the application.
 */