package _03_synchronize._03_volatile;

public class _12_VolatileExampleClass {
    private volatile int count = 0;

    public boolean inc(){
        if(this.count == 10)
            return false;

        this.count ++;
        // red of variable
        // increment of variable
        // write of variable
        // writes visibility problem will arise if not made volatile.
        return true;
    }
}
