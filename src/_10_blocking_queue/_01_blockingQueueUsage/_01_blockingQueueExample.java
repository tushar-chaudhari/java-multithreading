package _10_blocking_queue._01_blockingQueueUsage;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class _01_blockingQueueExample {
    public static void main(String[] args) {
        BlockingQueue arrayBlockingQueue  = new ArrayBlockingQueue(3);
        BlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();

        // java.util.concurrent.DelayQueue
        // java.util.concurrent.LinkedBlockingDeque
        // java.util.concurrent.LinkedTransferQueue
        // java.util.concurrent.PriorityBlockingQueue
        // java.util.concurrent.SynchronousQueue
    }
}
