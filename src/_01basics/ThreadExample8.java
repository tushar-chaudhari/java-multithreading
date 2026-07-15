package _01basics;

public class ThreadExample8 {
    public static class StoppableRunnable implements Runnable{
        private boolean stopRequested = false;

        public synchronized void requestStop(){
            this.stopRequested = true;
        }
        public synchronized boolean isStopRequested(){
            return this.stopRequested;
        }
        private void sleep(long milis){
            try{
                Thread.sleep(milis);
            } catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        @Override
        public void run(){
            System.out.println("StoppableRunnable is Running.");
            while( !isStopRequested() ){
                sleep(1000);
                System.out.println("...");
            }
            System.out.println("StoppableRunnable Stopped");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main Thread Started");
        StoppableRunnable stoppableRunnable = new StoppableRunnable();
        Thread thread = new Thread(stoppableRunnable, "The Thread");
        thread.start();

        try{
            Thread.sleep(5000);
        } catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Requesting StoppableRunnable to stop...");
        stoppableRunnable.requestStop();
        System.out.println("Main Thread finished");
    }
}
/*
Stopping a Thread manually
 */