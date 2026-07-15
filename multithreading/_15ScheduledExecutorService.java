package multithreading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class _15ScheduledExecutorService {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Scheduled Task executed at: " + System.currentTimeMillis());
        }, 0, 2, TimeUnit.SECONDS);
        Thread.sleep(3000);
        scheduler.shutdown();
    }
}
/*
 * Adds Task Sceduling capabilities
 * Ideal for repeatated Tasks with Delays 
 * 
 * Output of above code:
 * Scheduled Task executed at: 1761704703542
    Scheduled Task executed at: 1761704705550
 */