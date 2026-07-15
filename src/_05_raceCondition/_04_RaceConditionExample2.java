package _05_raceCondition;

public class _04_RaceConditionExample2 {
    public static void main(String[] args) {
        _03_CounterSynchronized counter = new _03_CounterSynchronized();
        Thread thread1 = new Thread(getRunnable(counter, "Thread1 final count : "));
        Thread thread2 = new Thread(getRunnable(counter, "Thread2 final count : "));

        thread1.start();
        thread2.start();
    }
    private static Runnable getRunnable(_03_CounterSynchronized counter, String message){
        return () -> {
            for(int i = 0 ; i < 1_00_000; i ++){
                counter.incAndGet();
            }
            System.out.println(message + counter.get());
        };
    }
}
