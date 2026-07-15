package _14_ThreadSignaling;

public class _03_ThreadSignalingExample1 {
    public static void main(String[] args) {
        _02_SignalCarrier signalCarrier = new _02_SignalCarrier();
        Thread waiter = new Thread( () -> {
            try {
                signalCarrier.doWait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        Thread notifier = new Thread( () -> {
            signalCarrier.doNotify();
        });
        notifier.start();
        waiter.start();
    }
}