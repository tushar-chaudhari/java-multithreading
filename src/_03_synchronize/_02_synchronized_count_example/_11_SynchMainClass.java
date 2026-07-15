package _03_synchronize._02_synchronized_count_example;

public class _11_SynchMainClass {
    public static void main(String[] args) throws InterruptedException {
        _09_SynchronizeClass synchronizeClass = new _09_SynchronizeClass();
        _10_Not_SynchronizedClass notSynchronizedClass = new _10_Not_SynchronizedClass();
        Thread t1 = new Thread(() ->{
           for(int i = 0; i < 1_00_000; i ++){
               synchronizeClass.incCount();
           }
           System.out.println("Thread name : " + Thread.currentThread().getName() + " Count : " + synchronizeClass.getCount());
        },"Thread 1");

        Thread t2 = new Thread(() ->{
            for(int i = 0; i < 1_00_000; i ++){
                synchronizeClass.incCount();
            }
            System.out.println("Thread name : " + Thread.currentThread().getName() + " Count : " + synchronizeClass.getCount());
        }, "Thread 2");

        t1.start();
        t2.start();
        // at least in one of the thread we will have correct count i.e 2 million

        //Thread.sleep(5000);
//        Thread t3 = new Thread(() ->{
//            for(int i = 0; i < 1_00_000; i ++){
//                notSynchronizedClass.incCount();
//            }
//            System.out.println("Thread name : " + Thread.currentThread().getName() + " Count : " + notSynchronizedClass.getCount());
//        },"Thread 3");
//
//        Thread t4 = new Thread(() ->{
//            for(int i = 0; i < 1_00_000; i ++){
//                notSynchronizedClass.incCount();
//            }
//            System.out.println("Thread name : " + Thread.currentThread().getName() + " Count : " + notSynchronizedClass.getCount());
//        }, "Thread 4");
//
//        t3.start();
//        t4.start();
        // T3 and t4 are not synchronized, so output will differ everytime
    }
}
/*
op:
Thread name : Thread 1 Count : 200000
Thread name : Thread 2 Count : 160081
Thread name : Thread 3 Count : 130476
Thread name : Thread 4 Count : 151723
 */