package _11_compareandswap;

public class _05_ProblematicLock implements _01_MyLock{
    private volatile boolean isLocked = false;
    @Override
    public void lock() {
        while(isLocked){
            /*
                busy wait until this.locked == false
                here the main problem is many threads can exit from while loop, ideally only one tread should exit.
             */
        }
        isLocked = true;
    }

    @Override
    public void unlock() {
        isLocked = false;
    }
}
