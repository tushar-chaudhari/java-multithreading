package _16_ConcurrentMap;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class _16_ConcurrentMap {
    public static void main(String[] args) {
        Map hashMap = new HashMap();
        Map hashtable = new Hashtable();
        Map map = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        /*
        - HashTable and ConcurrentHashMap are thread safe but HashMap is not thread safe.
        - ConcurrentHashMap is also thread-safe, but it is more efficient.
        - It does not lock the entire map for every operation. Instead, it allows multiple threads to read and update different parts of the map concurrently.
         */
        concurrentHashMap.put("Key", "Value");
        ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
        concurrentHashMap2.put("Key2", "Value2");
        String value2 = concurrentHashMap2.get("Key2");
        concurrentHashMap2.remove("Key2");

        Iterator<String> iterator = concurrentHashMap2.keySet().iterator();
        while(iterator.hasNext()){

        }
        // slipped conditions
        if(!concurrentHashMap2.containsKey("Key2")){
            concurrentHashMap2.put("Key2", "Value2");
        }
        // fix for slipped condition
        concurrentHashMap2.putIfAbsent("Key2", "Value2");
        concurrentHashMap2.computeIfAbsent("key2", (key) -> {
            System.out.println("absent key : " + key);
            return "val2";
        });

        concurrentHashMap2.computeIfPresent("key2", (key, value) -> {
            System.out.println("present key : " + key + ", value : " + value);
            return "";
        });
    }
}
