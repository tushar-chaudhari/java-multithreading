package _08_executorService;

import java.util.concurrent.*;

public class _05_ExecutorServiceExample5 {
    public static void main(String[] args) {
        ExecutorService executorService =
                Executors.newFixedThreadPool(1);

        Future future = executorService.submit(getCallable("Thread-1"));
        System.out.println(future.isDone());

        try {
            String result = (String) future.get();
            System.out.println(result);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        System.out.println(future.isDone());

        executorService.shutdown();
    }
    public static Callable getCallable(String msg){
        return new Callable() {
            @Override
            public Object call() throws Exception {
                String completeMsg =
                        Thread.currentThread().getName() + " :" + msg;
                return completeMsg;
            }
        };
    }
}
