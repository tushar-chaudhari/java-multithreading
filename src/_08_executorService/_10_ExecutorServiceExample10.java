package _08_executorService;

import java.util.concurrent.*;

public class _10_ExecutorServiceExample10 {
    public static void main(String[] args) {
        ExecutorService executorService =
                Executors.newFixedThreadPool(1);

        Future future =
                executorService.submit(newCallable("Task 1"));
        System.out.println(future.isDone());
        boolean mayInterrut = false;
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
op :
false
true
cannot call Future.get() since task was cancelled
true
 */
