package _06_ThreadPool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class _02_ThreadPool {
    private BlockingQueue<Runnable> taskQueue = null;
    private List<_03_PoolThreadRunnable> runnables = new ArrayList<>();
    private boolean isStopped = false;
    public _02_ThreadPool(int numOfThreads, int maxNoOfTasks) {
        taskQueue = new ArrayBlockingQueue<>(maxNoOfTasks);
        for(int i = 0; i < numOfThreads; i ++){
            _03_PoolThreadRunnable poolThreadRunnable =
                    new _03_PoolThreadRunnable(taskQueue);

            runnables.add(poolThreadRunnable);
        }
        for(_03_PoolThreadRunnable runnable : runnables){
            new Thread(runnable).start();
        }
    }

    public synchronized void stop() {
        this.isStopped = true;
        for(_03_PoolThreadRunnable runnable : runnables) {
            runnable.doStop();
        }
    }

    public synchronized void execute(Runnable task) throws Exception{
        if(this.isStopped) throw new IllegalArgumentException("Threadpool is stopeed");
        taskQueue.offer(task);
    }

    public synchronized void waitUntilAllTasksFinished() {
        while(this.taskQueue.size() > 0){
            try{
                Thread.sleep(1);
            }catch(Exception e){
                e.printStackTrace();
            }
        }
    }
}
