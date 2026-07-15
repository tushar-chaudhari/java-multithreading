package multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class _20SomeScheduledExectorServiceMethods {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
        scheduledExecutorService.schedule(() -> {
            System.out.println("Task executed after a delay of 3 seconds.");
        }, 3, java.util.concurrent.TimeUnit.SECONDS);

        scheduledExecutorService.scheduleAtFixedRate(() -> {
            System.out.println("Task Repeating  after a every of 2 seconds.");
        }, 0, 2, TimeUnit.SECONDS);

        Thread.sleep(5000);
        scheduledExecutorService.shutdown();
    }
}
/*
 * Output of above code:
    Task Repeating  after a every of 2 seconds.
    Task Repeating  after a every of 2 seconds.
    Task executed after a delay of 3 seconds.
    Task Repeating  after a every of 2 seconds.
 */