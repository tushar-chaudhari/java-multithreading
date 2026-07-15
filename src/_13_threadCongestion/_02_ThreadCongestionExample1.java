package _13_threadCongestion;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class _02_ThreadCongestionExample1 {
    public static void main(String[] args) {
        int objectsToProduce = 1_000_000;

        BlockingQueue<String> blockingQueue     =
                new ArrayBlockingQueue<String>(objectsToProduce);

        _01_ConsumerRunnable[]    consumerRunnables =
                new _01_ConsumerRunnable[3];

        synchronized (_02_ThreadCongestionExample1.class){
            for(int i=0; i<consumerRunnables.length; i++) {
                consumerRunnables[i] = new _01_ConsumerRunnable(blockingQueue);
                Thread consumingThread = new Thread(consumerRunnables[i]);
                consumingThread.start();
            }
        }

        Thread producingThread = new Thread(() -> {
            for(int i=0; i<objectsToProduce; i++) {
                try {
                    blockingQueue.put("" + i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("All objects produced!");
            System.out.println("  => produced " + objectsToProduce);
            synchronized (_02_ThreadCongestionExample1.class) {
                for (int i = 0; i < consumerRunnables.length; i++) {
                    consumerRunnables[i].stop();
                }
            }
        });
        producingThread.start();


    }
}
/*
one producer,one blocking queue, multiple consumer
op:
Thread-0 consumer started.
Thread-1 consumer started.
Thread-2 consumer started.
All objects produced!
  => produced 1000000
Stopping Thread : Thread-3
Stopping Thread : Thread-3
Stopping Thread : Thread-3
Thread-0 finishing up
Thread-2 finishing up
Thread-1 finishing up
Thread-2 consumer finished: 317074
Thread-0 consumer finished: 317250
Thread-1 consumer finished: 365676
 */