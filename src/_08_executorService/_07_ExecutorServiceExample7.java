package _08_executorService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class _07_ExecutorServiceExample7 {
    public static void main(String[] args) {
        List<Callable<String>> collection
                = new ArrayList<Callable<String>>();
        collection.add(getCallable("Thread-1"));
        collection.add(getCallable("Thread-2"));
        collection.add(getCallable("Thread-3"));

        ExecutorService executorService =
                Executors.newFixedThreadPool(1);

        try {
            List<Future<String>> results = executorService.invokeAll(collection);
            for(Future future : results){
                System.out.println(future.get());
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        executorService.shutdown();

    }
    public static Callable<String> getCallable(String msg){
        return new Callable<String>() {
            @Override
            public String call() throws Exception {
                String completeMsg =
                        Thread.currentThread().getName() + " : " + msg;
                return completeMsg;
            }
        };
    }
}
