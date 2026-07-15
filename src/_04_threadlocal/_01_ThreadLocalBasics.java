package _04_threadlocal;

public class _01_ThreadLocalBasics {
    public static void main(String[] args) {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();

        Thread t1 = new Thread(() ->{
           threadLocal.set("Thread 1");
           try{
               Thread.sleep(2000);
           }catch(InterruptedException e){
               e.printStackTrace();
           }
            System.out.println(threadLocal.get());
        });

        Thread t2 = new Thread(() ->{
            threadLocal.set("Thread 2");
            try{
                Thread.sleep(2000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
            System.out.println(threadLocal.get());
        });

        t1.start();
        t2.start();
    }
}
/*
Value stored internally will be stored separately for each thread,
so when t1 sets the value to "Thread 1", it will not affect the value stored for t2,
which is set to "Thread 2". When we call threadLocal.get() in each thread,
it will return the value specific to that thread,
demonstrating that ThreadLocal provides thread-specific storage.
 */