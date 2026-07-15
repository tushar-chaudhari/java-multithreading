package _03_synchronize._02_synchronized_count_example;

public class _10_Not_SynchronizedClass {
    private int count = 0;

    public void incCount(){
        count ++;
    }
    public int getCount(){
        return this.count;
    }
}
