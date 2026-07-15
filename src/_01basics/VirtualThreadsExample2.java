package _01basics;

import java.util.ArrayList;
import java.util.List;

public class VirtualThreadsExample2 {
    public static void main(String[] args) {
        System.out.println("Testing Platform Threads...");
        createAndTestPlatformThread();
        System.out.println("Testing Virtual Threads...");
        createAndTestVirtualThread();
    }

    public static void createAndTestPlatformThread(){
        List<Thread> threads = new ArrayList<>();
        int threadCount = 100_000;
        long start = System.currentTimeMillis();
        for (int i = 0; i < threadCount; i++) {
            int threadIndex = i;
            Thread thread = new Thread(() -> {
                // Simulate some work
                int result = 1;
                for(int j = 0; j < 10; j ++){
                    result *= (j + 1);
                }
                //System.out.println("Result [" + threadIndex +"]:" + result);
            });
            threads.add(thread);
            thread.start();
        }

        for(int i = 0; i < threads.size(); i ++){
            try {
                threads.get(i).join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        long end = System.currentTimeMillis();
        System.out.println("Total time taken: " + (end - start) + " ms");
    }
    public static void createAndTestVirtualThread(){
        List<Thread> vThreads = new ArrayList<>();
        int vThreadCount = 100_000;
        long start = System.currentTimeMillis();
        for (int i = 0; i < vThreadCount; i++) {
            int vThreadIndex = i;
            Thread vThread = Thread.startVirtualThread(() -> {
                // Simulate some work
                int result = 1;
                for(int j = 0; j < 10; j ++){
                    result *= (j + 1);
                }
                //System.out.println("Result [" + vThreadIndex +"]:" + result);
            });
            vThreads.add(vThread);
        }

        for(int i = 0; i < vThreads.size(); i ++){
            try {
                vThreads.get(i).join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        long end = System.currentTimeMillis();
        System.out.println("Total time taken: " + (end - start) + " ms");
    }

}
/*
Op :

Testing Platform Threads...
Total time taken: 16128 ms
Testing Virtual Threads...
Total time taken: 171 ms


What This Means
Platform Threads (62 seconds):
OS struggled to create 100,000 native threads
Created them in waves/batches
Each wave had to wait for previous waves to complete
Serialization happened due to OS resource limits
Virtual Threads (7.8 seconds):
All 100,000 threads created nearly instantly
All sleeping concurrently on just ~10-20 OS carrier threads
Close to theoretical 5 seconds (the extra ~3s is JVM overhead, thread coordination, warmup)
Why Not Exactly 5 Seconds with Virtual Threads?
The 7.8 seconds includes:

Thread creation time (100,000 virtual threads)
Scheduling overhead (JVM managing virtual threads)
JVM startup/warmup
join() overhead (waiting for all threads)
Still 8x faster than platform threads!


 */
