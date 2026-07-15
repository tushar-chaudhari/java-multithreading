package multithreading;

public class _23SynchronisationExample1 {
    public static void main(String[] args) {
        CounterIncrDecrSynchronisedExample counter = new CounterIncrDecrSynchronisedExample();
        Thread incrementThread = new Thread(() -> {
            for (int i = 0; i < 15; i++) {
                counter.increment();
            }
        }, "Increment-Thread");

        Thread decrementThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.decrement();
            }
        }, "Decrement-Thread");

        incrementThread.start();
        decrementThread.start();

        try {
            incrementThread.join();
            decrementThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Counter Value: " + counter.getCounter());
    }
}
class CounterIncrDecrSynchronisedExample{
    Object lock = new Object();
    private int counter = 100;

    public void increment() {
        System.out.println("Non Synchronised block - (Pre Processing) " + Thread.currentThread().getName());
        synchronized (lock) {
            System.out.println("=============================");
            System.out.println("Synchronised block - (Processing) " + Thread.currentThread().getName());
            try {
                Thread.sleep(2000); // Simulating some processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            } 
            counter++;
            System.out.println("Counter Value : "+ counter);
            System.out.println("=============================");
            
        }
        System.out.println("Non Synchronised block - (Post Processing) " + Thread.currentThread().getName());
      
    }

    public void decrement() {
        System.out.println("Non Synchronised block - (Pre Processing) " + Thread.currentThread().getName());
        synchronized (lock) {
            System.out.println("=============================");
            System.out.println("Synchronised block - (Processing) " + Thread.currentThread().getName());
            try {
                Thread.sleep(2000); // Simulating some processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            } 
            counter--;
            System.out.println("Counter Value : "+ counter);
            System.out.println("=============================");
        }
        System.out.println("Non Synchronised block - (Post Processing) " + Thread.currentThread().getName());
    }

    public int getCounter() {
        return counter;
    }
}
