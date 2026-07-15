package multithreading;

public class _03SleepAndWaitAnotherExample {

    public static void main(String[] args) {
        SharedResource shared = new SharedResource();
        Thread t1 = new Thread(shared::waitExample, "Thread-1");
        Thread t2 = new Thread(shared::waitExample, "Thread-2");

        Thread anotherThread = new Thread(() -> {
            try {
                Thread.sleep(2000);
                shared.notifyExample();
                Thread.sleep(2000);
                shared.notifyExample();
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
        }, "Notifier-Thread");

        t1.start();
        t2.start();
        anotherThread.start();
    }

    // Nested helper class
    static class SharedResource {
        public synchronized void waitExample() {
            try {
                System.out.println(Thread.currentThread().getName() + " is going to wait.");
                wait();
                System.out.println(Thread.currentThread().getName() + " is notified and resumed.");
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted while waiting.");
            }
        }

        public synchronized void notifyExample() {
            System.out.println(Thread.currentThread().getName() + " is going to notify.");
            notify();
        }

        public synchronized void synchronizedMethod() {
            System.out.println(Thread.currentThread().getName() + " has acquired the lock.");
            try {
                System.out.println(Thread.currentThread().getName() + " is going to sleep for 3 seconds.");
                Thread.sleep(3000);
                System.out.println(Thread.currentThread().getName() + " woke up and still holds the lock.");
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " was interrupted.");
            }
            System.out.println(Thread.currentThread().getName() + " is releasing the lock.");
        }
    }

    // Another static nested class with main method
    static class SleepLockExample {
        public static void main(String[] args) {
            SharedResource shared = new SharedResource();
            Thread t1 = new Thread(shared::synchronizedMethod, "Thread-1");
            Thread t2 = new Thread(shared::synchronizedMethod, "Thread-2");

            t1.start();
            t2.start();
        }
    }
}