package _05_raceCondition;

public class _06_RaceConsitionExample6 {
    public static void main(String[] args) {
        _01_Counter counter1 = new _01_Counter();
        _01_Counter counter2 = new _01_Counter();

        Thread thread1 = new Thread(getRunnable(counter1, counter2));
        Thread thread2 = new Thread(getRunnable(counter2, counter1));

        thread1.start();
        thread2.start();

    }
    private static Runnable getRunnable(_01_Counter counterA, _01_Counter counterB){
        return () ->{
            for(int i = 0; i < 1_000_000; i ++){
                counterA.incAndGet();
            }
            System.out.println("Thread 1 counter A : " + counterA.get());
            System.out.println("Thread 2 counter A : " + counterB.get());
        };
    }
}
/*
Two threads access same objects but not write to same variable.
Not a race condition, only a visibility problem.
 */
