package _01basics;

public class VirtualThreadEample {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            for(int i = 0; i < 10; i ++){
                System.out.println("Index : " + i);
            }
        };

        Thread vThread1 = Thread.ofVirtual().start(runnable);

        // Ex: 2 create a virtual thrad but don't start it
        Thread vThread2 = Thread.ofVirtual().unstarted(runnable);

        // starting unstarted Thread

        vThread2.start();
        try{
            vThread2.join();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
/*
Virtual Threads have less memory thread stack as compared to platform thread.
virtual Thread --> platform Thread --> OS Level Thread
 */