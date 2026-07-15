package _04_threadlocal;

public class _03_ThreadLocalInitialValueExample {
    public static void main(String[] args) {
        ThreadLocal<Object> threadLocal1 = new ThreadLocal<>(){
            @Override
            protected Object initialValue() {
                return new Object();
            }
        };
        ThreadLocal<Object> threadLocal2 = ThreadLocal.withInitial(Object::new);

        Thread thread1 = new Thread(() -> {
            System.out.println("threadLocal1 : " + threadLocal1.get());
            System.out.println("threadLocal2 : " + threadLocal2.get());
        });

        Thread thread2 = new Thread(() -> {
            System.out.println("threadLocal1 : " + threadLocal1.get());
            System.out.println("threadLocal2 : " + threadLocal2.get());
        });
        thread1.start();
        thread2.start();
    }
}
/*
threadlocal is a thread specific storage, so we will have 4 different copies.
op :
threadLocal1 : java.lang.Object@924c7ee
threadLocal1 : java.lang.Object@6fa82e47
threadLocal2 : java.lang.Object@7e338ba
threadLocal2 : java.lang.Object@2052c7f9
 */