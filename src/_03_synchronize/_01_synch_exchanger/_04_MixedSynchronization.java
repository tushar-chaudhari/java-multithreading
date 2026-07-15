package _03_synchronize._01_synch_exchanger;

public class _04_MixedSynchronization {
    public static Object staticObj = null;

    public static synchronized void setStaticObj(Object obj){
        staticObj = obj;
    }

    public Object instanceObj = null;

    public synchronized void setInstanceObj(Object obj){
        instanceObj = obj;
    }
}
