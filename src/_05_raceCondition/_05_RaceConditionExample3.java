package _05_raceCondition;

public class _05_RaceConditionExample3 {
    public static void main(String[] args) {
        _01_Counter counter = new _01_Counter();
        Thread thread1 = new Thread(getWriter(counter));
        Thread thread2 = new Thread(getReader(counter));

        thread1.start();
        thread2.start();

    }
    private static Runnable getWriter(_01_Counter counter){
        return () ->{
            for(int i = 0; i < 1_000_000; i ++){
                counter.incAndGet();
            }
            System.out.println("Thread 1 final count : " + counter.get());
        };
    }
    private static Runnable getReader(_01_Counter counter){
        return () -> {
            for (int i = 0; i < 5; i ++){
                try{
                    Thread.sleep(1000);
                }catch(Exception e){
                    e.printStackTrace();
                }
                System.out.println("Thread2 count is : " + counter.get());
            }
        };
    }
}
/*
Actually here there is no race condition, as one thread is writing and other is only reading.
It has visibility problem, as we dont know when variable gets written to main memory.
 */