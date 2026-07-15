package _05_raceCondition;


public class _02_RaceConditionsExample {
    public static void main(String[] args) {
        _01_Counter counter = new _01_Counter();
        Thread thread1 = new Thread(getRunnable(counter, "Thread1 final count : "));
        Thread thread2 = new Thread(getRunnable(counter, "Thread2 final count : "));

        thread1.start();
        thread2.start();

    }
    private static Runnable getRunnable(_01_Counter counter, String message){
        return () -> {
            for(int i = 0 ; i < 1_00_000; i ++){
                counter.incAndGet();
            }
            System.out.println(message + counter.get());
        };
    }
}
/*
This is example of Read Modify Write Race condition example as we won't get 2 million count.
 */
