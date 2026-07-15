package _10_blocking_queue._02_ProducerConsumerExample;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class _01_ProducerConsumerExample {
    public static void main(String[] args) {
        BlockingQueue<String> blockingQueue  =
                new ArrayBlockingQueue<>(3);

        _03_Producer producer = new _03_Producer(blockingQueue);
        _02_Consumer consumer1 = new _02_Consumer(blockingQueue);
        _02_Consumer consumer2 = new _02_Consumer(blockingQueue);

        Thread producerThread = new Thread(producer);
        Thread consumerThread1 = new Thread(consumer1);
        Thread consumerThread2 = new Thread(consumer2);
        producerThread.start();
        consumerThread1.start();
        consumerThread2.start();
    }
}
