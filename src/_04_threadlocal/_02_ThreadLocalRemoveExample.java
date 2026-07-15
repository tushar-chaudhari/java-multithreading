package _04_threadlocal;

public class _02_ThreadLocalRemoveExample {
    public static void main(String[] args) {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();

        Thread t1 = new Thread(() ->{
            threadLocal.set("Thread 1");
            System.out.println(threadLocal.get());
            threadLocal.remove();
            System.out.println(threadLocal.get());
        });

        Thread t2 = new Thread(() ->{
            threadLocal.set("Thread 2");
            System.out.println(threadLocal.get());
            try{
                Thread.sleep(3000);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
            System.out.println(threadLocal.get());
            threadLocal.remove();
            System.out.println(threadLocal.get());
        });

        t1.start();
        t2.start();
    }
}
