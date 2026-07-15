package _03_synchronize._01_synch_exchanger;

public class _06_ShareMonitorObject {
    private Object monitor = null;
    private int counter = 0;

    public _06_ShareMonitorObject(Object monitor){
        if(monitor == null){
            throw new IllegalArgumentException("Monitor Object cannot be null");
        }
        this.monitor = monitor;
    }

    public void incrCount(){
        synchronized (this.monitor){
            counter ++;
        }
    }

    public static void main(String[] args) {
        Object monitor = new Object();
        _06_ShareMonitorObject shareMonitorObject1 = new _06_ShareMonitorObject(monitor);

        _06_ShareMonitorObject shareMonitorObject2 = new _06_ShareMonitorObject(monitor);

        shareMonitorObject1.incrCount();
        shareMonitorObject2.incrCount();

        Object monitor2 = new Object();
        _06_ShareMonitorObject shareMonitorObject3 = new _06_ShareMonitorObject(monitor2);
    }
}
