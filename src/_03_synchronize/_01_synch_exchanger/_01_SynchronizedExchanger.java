package _03_synchronize._01_synch_exchanger;

public class _01_SynchronizedExchanger {
    Object obj = null;
    public _01_SynchronizedExchanger(){}
    public _01_SynchronizedExchanger(Object obj){
        this.obj = obj;
    }

    public synchronized void setObject(Object obj){
        this.obj = obj;
    }

    public synchronized Object getObject(){
        return this.obj;
    }

    public void setObj(Object obj){
        synchronized (this){
            this.obj = obj;
        }
    }

    public synchronized Object getObj(){
        synchronized (this) {
            return this.obj;
        }
    }
}
/*
_02_SynchronisedExchanger is dependent upon _01_SynchronizedExchanger
 */
