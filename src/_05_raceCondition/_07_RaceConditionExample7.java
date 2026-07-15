package _05_raceCondition;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class _07_RaceConditionExample7 {
    public static void main(String[] args) {
        Map<String, String> sharedMap = new ConcurrentHashMap<>();
        Thread thread1 = new Thread(getRunnable(sharedMap));
        Thread thread2 = new Thread(getRunnable(sharedMap));

        thread1.start();
        thread2.start();

        Thread thread3 = new Thread(getRunnableSynchronized(sharedMap));
        Thread thread4 = new Thread(getRunnableSynchronized(sharedMap));
        thread3.start();
        thread4.start();
    }
    private static Runnable getRunnable(Map<String, String> sharedMap){
        return () -> {
          for(int i = 0; i < 1_000_000; i ++){
              if(sharedMap.containsKey("key")){
                  // here both thread can come inside at same time, but only one thread can remove it.
                  // check then act
                  String value = sharedMap.remove("key");
                  if(value == null) {
                      System.out.println("Iteration " + i + " :value was null");
                  }
              }else{
                  sharedMap.put("key", "value");
              }
          }
        };
    }

    private static Runnable getRunnableSynchronized(Map<String, String> sharedMap){
        return () -> {
            for(int i = 0; i < 1_000_000; i ++){
                synchronized(sharedMap){
                    if(sharedMap.containsKey("key")){
                        // here both thread can come inside at same time, but only one thread can remove it.
                        // check then act
                        String value = sharedMap.remove("key");
                        if(value == null) {
                            System.out.println("Iteration " + i + " :value was null");
                        }
                    }else{
                        sharedMap.put("key", "value");
                    }
                }
            }
        };
    }
}
/*
we will get a lot of iterations which has value null.
check then act
 */