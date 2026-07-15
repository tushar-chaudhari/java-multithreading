package multithreading;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class _17ScheduledThreadPoolExecutor {
    public static void main(String[] args) throws InterruptedException {
        ScheduledThreadPoolExecutor scheduledExecutor = new ScheduledThreadPoolExecutor(2);
        scheduledExecutor.scheduleAtFixedRate(() -> {
            System.out.println("Scheduled Task executed at: " + System.currentTimeMillis());
        }, 0, 2, TimeUnit.SECONDS);
        scheduledExecutor.schedule(() -> {
            System.out.println("One-time Scheduled Task executed at: " + System.currentTimeMillis());
        }, 5, TimeUnit.SECONDS);
        Thread.sleep(10000);
        scheduledExecutor.shutdown();
    }
}
/*
 * Implementation of ScheduledExecutorService
 * 1. What is difference between scheduleAtFixedRate() and schedule() ?
 * - scheduleAtFixedRate(): Schedules a task to run repeatedly at fixed intervals, starting after an initial delay.
 * - schedule(): Schedules a one-time task to run after a specified delay. 
 * 
 * Output of above code:
    Scheduled Task executed at: 1761705669691
    Scheduled Task executed at: 1761705671705
    Scheduled Task executed at: 1761705673691
    One-time Scheduled Task executed at: 1761705674707
    Scheduled Task executed at: 1761705675691
    Scheduled Task executed at: 1761705677692
    Scheduled Task executed at: 1761705679693
 */