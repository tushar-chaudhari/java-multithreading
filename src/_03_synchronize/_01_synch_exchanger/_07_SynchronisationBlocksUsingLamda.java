package _03_synchronize._01_synch_exchanger;

import java.util.function.Consumer;

public class _07_SynchronisationBlocksUsingLamda {
    private static Object object = null;

    public static synchronized void setObject(Object o){

    }
    public static void consumeObject(Consumer consumer){
        consumer.accept(object);
    }

    public static void main(String[] args) {
        consumeObject( (obj) -> {
            // not recommended to use String as a monitor object like "abc"
            // we can't use this in lambda as a monitor
            synchronized (_07_SynchronisationBlocksUsingLamda.class){
                System.out.println(obj);
                System.out.println("This is implementation of consumer accept method");
            }
        });
    }
}
