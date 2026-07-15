package _09_Deadlock._01_DeadlockExamples;

public class _02_DeadlockUsingSyncBlocks {
    public static void main(String[] args) {
        Object object1 = new Object();
        Object object2 = new Object();

        Runnable runnable1 = new _02A_RunnableSync(object1, object2);
        Runnable runnable2 = new _02B_RunnableSync(object1, object2);

        Thread thread1 = new Thread(runnable1, "Thread-1");
        Thread thread2 = new Thread(runnable2, "Thread-2");;

        thread1.start();
        thread2.start();
    }
}
