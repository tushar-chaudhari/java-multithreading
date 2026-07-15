package _14_ThreadSignaling;

public class _02_SignalCarrier {
    public void doWait() throws InterruptedException{
        synchronized(this) {
            System.out.println(Thread.currentThread().getName() + " calling wait()");
            this.wait();
            System.out.println(Thread.currentThread().getName() + " exited wait()");
        }
    }
    public void doNotify() {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " calling notify()");
            this.notify();
            System.out.println(Thread.currentThread().getName() + " exited notify()");
        }
    }
    public void doNotifyAll() {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " calling notify()");
            this.notifyAll();
            System.out.println(Thread.currentThread().getName() + " exited notify()");
        }
    }
}
/*
It is possible that we can miss signal considering above use of signal carrier class.
For example, if thread A calls doWait() and then thread B calls doNotify() before thread A actually goes into waiting state, then thread A will miss the signal and will wait indefinitely.
notify() will wakeup one waiting thread while notifyAll() will wakeup all waiting threads. If there are no waiting threads, then notify() and notifyAll() will do nothing.
 */