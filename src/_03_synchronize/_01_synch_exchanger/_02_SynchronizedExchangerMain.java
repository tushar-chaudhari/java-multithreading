package _03_synchronize._01_synch_exchanger;

public class _02_SynchronizedExchangerMain {
    public static void main(String[] args) {
        _01_SynchronizedExchanger synchronizedExchanger = new _01_SynchronizedExchanger();
        Thread thread1 = new Thread(
                new Runnable() {
                    @Override
                    public void run() {
                        for(int i = 9 ; i < 1000; i ++){
                            synchronizedExchanger.setObject("" + i);
                        }
                    }
                }
        );

        Thread thread2 = new Thread(
                new Runnable() {
                    @Override
                    public void run() {
                        for(int i = 9 ; i < 1000; i ++){
                            System.out.println(
                            synchronizedExchanger.getObject());
                        }
                    }
                }
        );

        thread1.start();
        thread2.start();
    }
}
/*
1. Synchronized methods are locked by instance, while synchronized blocks are locked by any monitor object.
2. Static Synchronized methods are locked by class, while non-static Synchronized methods are locked by instance.
3. Don't use String as a monitor objects, don't use primitive data types as well. Use current instance or simply Objects.
4. Java Synchronized blocks guarantees happens before relationship. After entering into synchronized block all visible values are directly read from main memory and just before exiting synchronized block all visible values are flushed to main memory. This guarantees visibility of changes to variables across threads.
    1. Upon entering a synchronized block, the thread's local cache is invalidated and it reads fresh values from main memory. Upon exiting, all changes made are flushed to main memory, ensuring that threads that subsequently acquire the same lock will see these changes
5. Limitations of Java Synchronized blocks:
    1. Only One thread can enter a synchronized block at a time.
    2. There is no guarantee about the sequence in which waiting threads gets access to the synchronized block.
6. Performance Overhead of entering and exiting synchronized blocks
    1. Low Overhead - when synchronized block is not locked
    2. High Overhead - when synchronized block is locked by another thread
 */