package _13_threadCongestion;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class _03_ThreadCongestionExample2 {
    public static void main(String[] args) {
        int objectsToProduce = 1_000_000;

        BlockingQueue<String>[] blockingQueues = new ArrayBlockingQueue[3];
        for(int i=0; i<blockingQueues.length; i++) {
            blockingQueues[i] = new ArrayBlockingQueue<String>(objectsToProduce);
        }

        _01_ConsumerRunnable[]    consumerRunnables = new _01_ConsumerRunnable[3];
        synchronized (_03_ThreadCongestionExample2.class){
            for(int i=0; i<consumerRunnables.length; i++) {
                consumerRunnables[i] = new _01_ConsumerRunnable(blockingQueues[i]);
                Thread consumingThread = new Thread(consumerRunnables[i]);
                consumingThread.start();
            }
        }

        Thread producingThread = new Thread(() -> {
            for(int i=0; i<objectsToProduce; i++) {
                try {
                    blockingQueues[i%blockingQueues.length].put("" + i);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("All objects produced!");
            System.out.println("  => produced " + objectsToProduce);

            synchronized (_03_ThreadCongestionExample2.class) {
                for(int i=0; i<consumerRunnables.length; i++) {
                    consumerRunnables[i].stop();
                }
            }

        });
        producingThread.start();
    }
}
/*
One producer, Multiple Blocking Queue, Multiple Consumers
op:
Thread-1 consumer started.
Thread-2 consumer started.
Thread-0 consumer started.
All objects produced!
  => produced 1000000
Stopping Thread : Thread-3
Stopping Thread : Thread-3
Stopping Thread : Thread-3
Thread-0 finishing up
Thread-1 finishing up
Thread-2 finishing up
Thread-0 consumer finished: 333334
Thread-2 consumer finished: 333333
Thread-1 consumer finished: 333333
 */
