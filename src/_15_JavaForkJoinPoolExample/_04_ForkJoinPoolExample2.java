package _15_JavaForkJoinPoolExample;

import java.util.concurrent.ForkJoinPool;

public class _04_ForkJoinPoolExample2 {
    public static void main(String[] args) {
        ForkJoinPool forkJoinPool1 = ForkJoinPool.commonPool();
        ForkJoinPool forkJoinPool2 = new ForkJoinPool(4);

        _01_MyRecursiveAction myRecursiveAction = new _01_MyRecursiveAction(123);
        forkJoinPool1.invoke(myRecursiveAction);

        _02_MyRecursiveTask myRecursiveTask = new _02_MyRecursiveTask(123);
        //long result = forkJoinPool1.invoke(myRecursiveTask);

        //System.out.println("Result: "+ result);
        sleep(1000); // Make sure all System.out.print() reaches console before app stops.
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}