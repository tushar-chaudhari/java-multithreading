package _10_blocking_queue._02_ProducerConsumerExample;

import java.util.concurrent.BlockingQueue;

public class _02_Consumer implements Runnable {
    BlockingQueue<String> blockingQueue = null;

    public _02_Consumer (BlockingQueue<String> queue) {
        this.blockingQueue = queue;
    }

    @Override
    public void run() {
        while(true){
            try {
                String element =
                        this.blockingQueue.take();
                String text = Thread.currentThread().getName() +
                        " consumed " + element;
                System.out.println(text);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}