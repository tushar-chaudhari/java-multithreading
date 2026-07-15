package _08_executorService;

import java.util.concurrent.*;

public class _09_ExecutorServiceExample9 {
    public static void main(String[] args) {
        ExecutorService executorService =
                Executors.newFixedThreadPool(1);

        Future future =
                executorService.submit(newCallable("Task 1"));
        System.out.println(future.isDone());
        boolean mayInterrut = false;
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        boolean wasCancelled = future.cancel(mayInterrut);
        System.out.println(wasCancelled);
        try{
            String result = (String) future.get();
            System.out.println(result);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (CancellationException e){
            System.out.println("cannot call Future.get() since task was cancelled");
        }
        System.out.println(future.isDone());
        executorService.shutdown();
    }
    public static Callable newCallable(String msg){
        return new Callable() {
            @Override
            public Object call() throws Exception {

                String completeMsg =
                        Thread.currentThread().getName() + " - " + msg;
                return  completeMsg;
            }
        };
    }
}
/*
future.cancel(false) meaning : Cancel this task, but do not interrupt it if it is already running.
If the task is already running:

The Future may be marked as cancelled
cancel() may return true
But the running thread is not interrupted
The task may continue running until it finishes normally
Its result will be ignored
Calling future.get() will throw CancellationException

Notice the diff between ex9 and ex10
op:
false
false
pool-1-thread-1 - Task 1
true
 */