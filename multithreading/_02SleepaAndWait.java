package multithreading;

public class _02SleepaAndWait {
    
}

class SleepExample{
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            try {
                System.out.println("Thread is going to sleep for 2 seconds.");
                Thread.sleep(2000); // Sleep for 2 seconds
                System.out.println("Thread woke up after sleeping.");
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted during sleep.");
            }
        });

        thread.start();
    }
    /*
     * When we call Thread.sleep(), the current thread pauses its execution for the specified duration (in milliseconds).
     */
}

class WaitNotifyExample {
    public static void main(String[] args){
        SharedResource shared = new SharedResource();
        Thread t1 = new Thread(() -> shared.waitExample(), "Thread-1");
        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(1000); // Ensure t1 starts and waits before notify
                shared.notifyExample();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Thread-2");
        t1.start();
        t2.start();
    }
}
class SharedResource {
    public synchronized void waitExample() {
        try {
            System.out.println(Thread.currentThread().getName() + " is going to wait.");
            wait(); // Releases the lock and waits
            System.out.println(Thread.currentThread().getName() + " is notified and resumed.");
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted while waiting.");
        }
    }

    public synchronized void notifyExample() {
        System.out.println(Thread.currentThread().getName() + " is going to notify.");
        notify(); // Notifies a waiting thread
    }
}
/*
 * What is difference between sleep() and wait() methods in Java?
 * - sleep() is a static method of Thread class whereas wait() is an instance method of Object class.
 * - sleep() can be called from any context whereas wait() can be called only from synchronized context.
 * - sleep() does not release the lock whereas wait() releases the lock.
 * - sleep() is used to pause the execution for a specified time whereas wait() is used for inter-thread communication.
 * - sleep() can be interrupted by another thread whereas wait() can be notified by another thread
 * 
 */