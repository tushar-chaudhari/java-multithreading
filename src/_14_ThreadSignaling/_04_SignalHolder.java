package _14_ThreadSignaling;

public class _04_SignalHolder {
    private boolean signalRaised    = false;
    private boolean isThreadWaiting = false;
    public void doNotify() {
        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " calling notify()");
            if(!this.isThreadWaiting){
                this.signalRaised = true;
            }
            this.notify();
            System.out.println(Thread.currentThread().getName() + " exited notify()");
        }
    }
    public void doWait() throws InterruptedException{
        synchronized(this) {
            if(this.signalRaised) {
                System.out.println(Thread.currentThread().getName() + " signal was already raised - lowering signal and returning");
                this.signalRaised = false;
                return;
            }
            System.out.println(Thread.currentThread().getName() + " calling wait()");
            this.isThreadWaiting = true;
            this.wait();
            this.isThreadWaiting = false;
            System.out.println(Thread.currentThread().getName() + " exited wait()");
        }
    }
}
/*
In this case, if we use this as Signal carrier then there is also possibility of missing notify() or notiftAll().
For Example, if doNotify() is called multiple times before doWait() is called, then only one signal is remembered because signalRaised is just a boolean. So, the second or later notifications are lost.
 */