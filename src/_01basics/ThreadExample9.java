package _01basics;

public class ThreadExample9 {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            while(true) {
                sleep(1000);
                System.out.println("Running");
            }
        };

        Thread thread = new Thread( runnable );
        thread.setDaemon(true);
        thread.start();
        sleep(3100);
    }
    public static void sleep(long milis){
        try{
            Thread.sleep(milis);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
/*
Example of Java Daemon Thread
even after main thread ended, still JVM is running because of the non-daemon thread is still running, to make it stop,
we can set the thread as daemon thread by calling setDaemon(true) before start the thread,
then when main thread ended, JVM will stop all daemon threads and exit.
In above example if we don't specify a daemon thread then JVM will be alive till thread finishes its execution.
 */