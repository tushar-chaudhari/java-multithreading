package _03_synchronize._02_synchronized_count_example;

public class _09_SynchronizeClass {
    private int count = 0;

    public void incCount(){
        synchronized(this){
            count ++;
        }
    }
    public int getCount(){
        synchronized (this){
            return this.count;
        }
    }
}
