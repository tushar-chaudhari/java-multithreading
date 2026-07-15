package _14_ThreadSignaling;

public class _06_SpuriousWakeupSignalGuard {
    Object myMonitorObject = new Object();
    boolean wasSignalled = false;
    public void doNotify(){
        synchronized(myMonitorObject){
            wasSignalled = true;
            myMonitorObject.notify();
        }
    }
    public void doWait() throws InterruptedException {
        synchronized(myMonitorObject){
            while(!wasSignalled){
                myMonitorObject.wait();
            }
            //clear signal and continue running.
            wasSignalled = false;
        }
    }
}
/*
Core Vulnerabilities of using if instead of while :
Using an if statement creates race conditions due to three distinct multithreading behaviors:
1) Spurious Wakeups: A thread can wake up from a wait() state without any thread calling notify() or notifyAll().
This is an artifact of how underlying operating systems handle hardware interrupts.
2) The notifyAll() Broadcast: When notifyAll() is fired, all waiting threads wake up and compete for the same object lock.
The thread that acquires the lock first will consume the shared resource. The remaining threads that acquire the lock next will discover the resource is gone.
 */