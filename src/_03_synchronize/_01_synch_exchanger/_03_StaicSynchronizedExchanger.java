package _03_synchronize._01_synch_exchanger;

public class _03_StaicSynchronizedExchanger {
    private static Object obj = null;

    public static synchronized void setObject(Object o){
        obj = o;
    }

    public static synchronized Object getObject(){
        return obj;
    }

    public void setObj(Object o){
        synchronized (_03_StaicSynchronizedExchanger.class){
            obj = o;
        }
    }

    public synchronized Object getObj(){
        synchronized (_03_StaicSynchronizedExchanger.class) {
            return obj;
        }
    }
}
