package _09_Deadlock._01_DeadlockExamples;

public class _02B_RunnableSync implements Runnable {
    Object object1 = null;
    Object object2 = null;
    public _02B_RunnableSync(Object object1, Object object2) {
        this.object1 = object1;
        this.object2 = object2;
    }
    @Override
    public void run(){
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + ": Attempting to enter sync block using object 2");
        synchronized (object2){
            System.out.println(threadName + ": Entered Sync block using object 2");
            try{
                Thread.sleep(3000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
            System.out.println(threadName + ": Attempting to enter sync block using object 1");
            synchronized (object1){
                System.out.println(threadName + ": Entered Sync block using object 1");
            }
        }
    }
}
