package _06_ThreadPool;

import java.util.concurrent.BlockingQueue;

public class _03_PoolThreadRunnable implements Runnable{
    private Thread thread = null;
    private BlockingQueue<Runnable> taskQueue = null;
    private boolean isStopped = false;
    public _03_PoolThreadRunnable(BlockingQueue<Runnable> taskQueue) {
        this.taskQueue = taskQueue;
    }

    @Override
    public void run() {
        this.thread = Thread.currentThread();
        while(!isStopped()){
            try{
                // take call is a blocked waiting call until it receives a runnable task to execute
                // it's a blocking call
                // Block the calling thread until an element becomes available
                Runnable runnable = taskQueue.take();
                runnable.run();
            }catch(Exception e){
                // keep pool thread alive
            }
        }
    }
    public synchronized void doStop(){
        isStopped = true;
        this.thread.interrupt();
    }
    public synchronized boolean isStopped(){
        return isStopped;
    }
}
